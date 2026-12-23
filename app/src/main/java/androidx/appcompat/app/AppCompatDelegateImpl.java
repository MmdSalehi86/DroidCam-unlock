package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.StandaloneActionMode;
import androidx.appcompat.view.SupportActionModeWrapper;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.FitWindowsViewGroup;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.ViewUtils;
import androidx.collection.SimpleArrayMap;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.LocaleListCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.LayoutInflaterCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.PopupWindowCompat;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleOwner;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.AbstractC1725x1ca0eae6;
import com.dev47apps.obsdroidcam.AbstractC2565tfZsNJMl;
import com.pairip.VMRunner;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.Callback, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public TextView f331vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public int f332yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f333RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public AutoNightModeManager f334yhKqkFVOXoB;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public PanelFeatureState f335hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int f336fZsNJMlCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public PanelFeatureState[] f337EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public View f338;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean f339x30d4d93a;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public CharSequence f340xb13f1487;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public boolean f341LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public boolean f342Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public MenuInflater f343OXoBRS;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean f344AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public PanelMenuPresenterCallback f345zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Object f346EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public LayoutIncludeDetector f347fZsNJMlCix;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean f348LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public AppCompatViewInflater f349puWeUzyh;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public Window f350XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean f351kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public AppCompatWindowCallback f352eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean f353SAaYbLdH;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public OnBackInvokedDispatcher f354hKqkFVO;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public PopupWindow f355x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final AppCompatCallback f356OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public ActionMode f357YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f358Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public boolean f359HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public ActionMenuPresenterCallback f360sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Context f361Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public Configuration f362xm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public ViewGroup f363YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public int f364qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public ActionBar f365YbLdHgw;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public OnBackInvokedCallback f366EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public boolean f367zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public int f368sNJMlC;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean f369MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public Runnable f370ixm;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public Rect f371Cixm;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public Rect f372HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public boolean f373JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public boolean f374Cixm;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final Runnable f375bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public DecorContentParent f376VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public ActionBarContextView f377Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public ViewPropertyAnimatorCompat f378Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean f379tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public AutoNightModeManager f380oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean f381oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean f382jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public static final SimpleArrayMap f330x9b5a29ab = new SimpleArrayMap();

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public static final boolean f328zyhKq = false;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public static final int[] f327JMlC = {R.attr.windowBackground};

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public static final boolean f329qkFVOXoBRSAaY = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$1, reason: invalid class name */
    public class AnonymousClass1 implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f383zyhKqkFVOX;

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (!m423zyhKqkFVOX(th)) {
                this.f383zyhKqkFVOX.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.f383zyhKqkFVOX.uncaughtException(thread, notFoundException);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean m423zyhKqkFVOX(Throwable th) {
            String message;
            return (th instanceof Resources.NotFoundException) && (message = th.getMessage()) != null && (message.contains("drawable") || message.contains("Drawable"));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$4, reason: invalid class name */
    public class AnonymousClass4 implements FitWindowsViewGroup.OnFitSystemWindowsListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ AppCompatDelegateImpl f386zyhKqkFVOX;

        @Override // androidx.appcompat.widget.FitWindowsViewGroup.OnFitSystemWindowsListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo425zyhKqkFVOX(Rect rect) {
            rect.top = this.f386zyhKqkFVOX.m418OXoBRSAaYbLdHg(null, rect);
        }
    }

    public class ActionBarDrawableToggleImpl implements ActionBarDrawerToggle.Delegate {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ AppCompatDelegateImpl f391zyhKqkFVOX;

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo250zyhKqkFVOX(int i) {
            ActionBar actionBarMo345OXoBRSAaYbL = this.f391zyhKqkFVOX.mo345OXoBRSAaYbL();
            if (actionBarMo345OXoBRSAaYbL != null) {
                actionBarMo345OXoBRSAaYbL.mo232OXoBRSAaYbL(i);
            }
        }
    }

    public interface ActionBarMenuCallback {
        View onCreatePanelView(int i);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        boolean mo429zyhKqkFVOX(int i);
    }

    public final class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        public ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo430EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
            AppCompatDelegateImpl.this.m415Cixm(menuBuilder);
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean mo431ixm(MenuBuilder menuBuilder) {
            Window.Callback callbackM363fZsNJMlCixm = AppCompatDelegateImpl.this.m363fZsNJMlCixm();
            if (callbackM363fZsNJMlCixm == null) {
                return true;
            }
            callbackM363fZsNJMlCixm.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    public class ActionModeCallbackWrapperV9 implements ActionMode.Callback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ActionMode.Callback f394zyhKqkFVOX;

        public ActionModeCallbackWrapperV9(ActionMode.Callback callback) {
            this.f394zyhKqkFVOX = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean mo432EcrQTnpuWeUzy(ActionMode actionMode, Menu menu) {
            return this.f394zyhKqkFVOX.mo432EcrQTnpuWeUzy(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean mo433RSAaYb(ActionMode actionMode, MenuItem menuItem) {
            return this.f394zyhKqkFVOX.mo433RSAaYb(actionMode, menuItem);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean mo434ixm(ActionMode actionMode, Menu menu) {
            ViewCompat.m4980zyhK(AppCompatDelegateImpl.this.f363YbLdHgwG);
            return this.f394zyhKqkFVOX.mo434ixm(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo435zyhKqkFVOX(ActionMode actionMode) {
            this.f394zyhKqkFVOX.mo435zyhKqkFVOX(actionMode);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f355x6428a58a != null) {
                appCompatDelegateImpl.f350XoBRSAaYbLdHgw.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f370ixm);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f377Cixm != null) {
                appCompatDelegateImpl2.m369Cixm();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f378Cixm = ViewCompat.m4996oBRSAaY(appCompatDelegateImpl3.f377Cixm).m5160EcrQTnpuWeUzy(0.0f);
                AppCompatDelegateImpl.this.f378Cixm.m5169qkFVOXoBRSAaY(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.ActionModeCallbackWrapperV9.1
                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                    public void mo427EcrQTnpuWeUzy(View view) {
                        AppCompatDelegateImpl.this.f377Cixm.setVisibility(8);
                        AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
                        PopupWindow popupWindow = appCompatDelegateImpl4.f355x6428a58a;
                        if (popupWindow != null) {
                            popupWindow.dismiss();
                        } else if (appCompatDelegateImpl4.f377Cixm.getParent() instanceof View) {
                            ViewCompat.m4980zyhK((View) AppCompatDelegateImpl.this.f377Cixm.getParent());
                        }
                        AppCompatDelegateImpl.this.f377Cixm.m884DjtfZs();
                        AppCompatDelegateImpl.this.f378Cixm.m5169qkFVOXoBRSAaY(null);
                        AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
                        appCompatDelegateImpl5.f378Cixm = null;
                        ViewCompat.m4980zyhK(appCompatDelegateImpl5.f363YbLdHgwG);
                    }
                });
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            AppCompatCallback appCompatCallback = appCompatDelegateImpl4.f356OXoBRSAa;
            if (appCompatCallback != null) {
                appCompatCallback.mo305qkFVOXoBRSAaY(appCompatDelegateImpl4.f357YbLdHgwGPDjtfZsN);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f357YbLdHgwGPDjtfZsN = null;
            ViewCompat.m4980zyhK(appCompatDelegateImpl5.f363YbLdHgwG);
            AppCompatDelegateImpl.this.m411DjtfZsNJ();
        }
    }

    public static class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static String m436EcrQTnpuWeUzy(Locale locale) {
            return locale.toLanguageTag();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m437zyhKqkFVOX(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    public static class Api24Impl {
        private Api24Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static LocaleListCompat m438EcrQTnpuWeUzy(Configuration configuration) {
            return LocaleListCompat.m4551ixm(configuration.getLocales().toLanguageTags());
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m439RSAaYb(Configuration configuration, LocaleListCompat localeListCompat) {
            configuration.setLocales(LocaleList.forLanguageTags(localeListCompat.m4556puWeUzyhK()));
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m440ixm(LocaleListCompat localeListCompat) {
            LocaleList.setDefault(LocaleList.forLanguageTags(localeListCompat.m4556puWeUzyhK()));
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m441zyhKqkFVOX(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static class Api26Impl {
        private Api26Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m442zyhKqkFVOX(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    public static class Api33Impl {
        private Api33Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static OnBackInvokedCallback m443EcrQTnpuWeUzy(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                public final void onBackInvoked() {
                    appCompatDelegateImpl.m368LdHgwGPDj();
                }
            };
            AbstractC2565tfZsNJMl.m26027zyhKqkFVOX(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m444ixm(Object obj, Object obj2) {
            AbstractC2565tfZsNJMl.m26027zyhKqkFVOX(obj).unregisterOnBackInvokedCallback(AbstractC1725x1ca0eae6.m23251zyhKqkFVOX(obj2));
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static OnBackInvokedDispatcher m445zyhKqkFVOX(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    public class AppCompatWindowCallback extends WindowCallbackWrapper {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f396VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public boolean f397RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public ActionBarMenuCallback f398EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public boolean f399LdHgwGPDjtfZsNJM;

        public AppCompatWindowCallback(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f397RSAaY) {
                return m674zyhKqkFVOX().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.m380SAaYbLdH(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m376puWeUzyh(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
            if (this.f396VOXoBRSAa) {
                m674zyhKqkFVOX().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof MenuBuilder)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            View viewOnCreatePanelView;
            ActionBarMenuCallback actionBarMenuCallback = this.f398EcrQTnpuWeUz;
            return (actionBarMenuCallback == null || (viewOnCreatePanelView = actionBarMenuCallback.onCreatePanelView(i)) == null) ? super.onCreatePanelView(i) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.m395EcrQTnpuWeUzyhK(i);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            if (this.f399LdHgwGPDjtfZsNJM) {
                m674zyhKqkFVOX().onPanelClosed(i, menu);
            } else {
                super.onPanelClosed(i, menu);
                AppCompatDelegateImpl.this.m422x9b5a29ab(i);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder menuBuilder = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
            if (i == 0 && menuBuilder == null) {
                return false;
            }
            if (menuBuilder != null) {
                menuBuilder.m761(true);
            }
            ActionBarMenuCallback actionBarMenuCallback = this.f398EcrQTnpuWeUz;
            boolean zOnPreparePanel = actionBarMenuCallback != null && actionBarMenuCallback.mo429zyhKqkFVOX(i);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i, view, menu);
            }
            if (menuBuilder != null) {
                menuBuilder.m761(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
            MenuBuilder menuBuilder;
            PanelFeatureState panelFeatureStateM391xm = AppCompatDelegateImpl.this.m391xm(0, true);
            if (panelFeatureStateM391xm == null || (menuBuilder = panelFeatureStateM391xm.f412fZsNJMl) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, menuBuilder, i);
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
            return null;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m446EcrQTnpuWeUzy(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f397RSAaY = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f397RSAaY = false;
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m447RSAaYb(Window.Callback callback, int i, Menu menu) {
            try {
                this.f399LdHgwGPDjtfZsNJM = true;
                callback.onPanelClosed(i, menu);
            } finally {
                this.f399LdHgwGPDjtfZsNJM = false;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m448ixm(Window.Callback callback) {
            try {
                this.f396VOXoBRSAa = true;
                callback.onContentChanged();
            } finally {
                this.f396VOXoBRSAa = false;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final android.view.ActionMode m449oBRSAaY(android.view.ActionMode.Callback callback) {
            SupportActionModeWrapper.CallbackWrapper callbackWrapper = new SupportActionModeWrapper.CallbackWrapper(AppCompatDelegateImpl.this.f361Cixm, callback);
            ActionMode actionModeM387RSAaYbLdHgwGPDjt = AppCompatDelegateImpl.this.m387RSAaYbLdHgwGPDjt(callbackWrapper);
            if (actionModeM387RSAaYbLdHgwGPDjt != null) {
                return callbackWrapper.m652oBRSAaY(actionModeM387RSAaYbLdHgwGPDjt);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int i) {
            return (AppCompatDelegateImpl.this.m357yhKqkFVOX() && i == 0) ? m449oBRSAaY(callback) : super.onWindowStartingActionMode(callback, i);
        }
    }

    public class AutoBatteryNightModeManager extends AutoNightModeManager {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final PowerManager f402ixm;

        public AutoBatteryNightModeManager(Context context) {
            super();
            this.f402ixm = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public IntentFilter mo450EcrQTnpuWeUzy() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo451RSAaYb() {
            AppCompatDelegateImpl.this.m390sNJMlCixm();
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int mo452ixm() {
            return Api21Impl.m437zyhKqkFVOX(this.f402ixm) ? 2 : 1;
        }
    }

    public abstract class AutoNightModeManager {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public BroadcastReceiver f404zyhKqkFVOX;

        public AutoNightModeManager() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public abstract IntentFilter mo450EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public abstract void mo451RSAaYb();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public abstract int mo452ixm();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m453zyhKqkFVOX() {
            BroadcastReceiver broadcastReceiver = this.f404zyhKqkFVOX;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f361Cixm.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f404zyhKqkFVOX = null;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m454oBRSAaY() {
            m453zyhKqkFVOX();
            IntentFilter intentFilterMo450EcrQTnpuWeUzy = mo450EcrQTnpuWeUzy();
            if (intentFilterMo450EcrQTnpuWeUzy == null || intentFilterMo450EcrQTnpuWeUzy.countActions() == 0) {
                return;
            }
            if (this.f404zyhKqkFVOX == null) {
                this.f404zyhKqkFVOX = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        VMRunner.invoke("jXOQJQN92rln9If0", new Object[]{this, context, intent});
                    }
                };
            }
            AppCompatDelegateImpl.this.f361Cixm.registerReceiver(this.f404zyhKqkFVOX, intentFilterMo450EcrQTnpuWeUzy);
        }
    }

    public class AutoTimeNightModeManager extends AutoNightModeManager {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final TwilightManager f407ixm;

        public AutoTimeNightModeManager(TwilightManager twilightManager) {
            super();
            this.f407ixm = twilightManager;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public IntentFilter mo450EcrQTnpuWeUzy() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo451RSAaYb() {
            AppCompatDelegateImpl.this.m390sNJMlCixm();
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public int mo452ixm() {
            return this.f407ixm.m513RSAaYb() ? 2 : 1;
        }
    }

    public class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m380SAaYbLdH(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m456EcrQTnpuWeUzy((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m416tfZsNJMlCixm(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m456EcrQTnpuWeUzy(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }
    }

    public static final class PanelFeatureState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f409EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Context f410DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f411RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public MenuBuilder f412fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public boolean f413EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public View f414lCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public Bundle f415DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean f416RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f417qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f418ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public View f419puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f420zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public ListMenuPresenter f421YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public boolean f422zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f423jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ViewGroup f424qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public boolean f425OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public boolean f426zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f427oBRSAaY;

        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState.SavedState.1
                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m461zyhKqkFVOX(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m461zyhKqkFVOX(parcel, null);
                }
            };

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public Bundle f428VOXoBRSAa;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public boolean f429EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public int f430hKqkFVOX;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static SavedState m461zyhKqkFVOX(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f430hKqkFVOX = parcel.readInt();
                boolean z = parcel.readInt() == 1;
                savedState.f429EcrQTnpuWeUz = z;
                if (z) {
                    savedState.f428VOXoBRSAa = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f430hKqkFVOX);
                parcel.writeInt(this.f429EcrQTnpuWeUz ? 1 : 0);
                if (this.f429EcrQTnpuWeUz) {
                    parcel.writeBundle(this.f428VOXoBRSAa);
                }
            }
        }

        public PanelFeatureState(int i) {
            this.f420zyhKqkFVOX = i;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m457EcrQTnpuWeUzy() {
            if (this.f419puWeUzyhK == null) {
                return false;
            }
            return this.f414lCixm != null || this.f421YbLdHgwGPDjtfZsN.m747zyhKqkFVOX().getCount() > 0;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m458RSAaYb(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            } else {
                themeNewTheme.applyStyle(androidx.appcompat.R.style.Theme_AppCompat_CompactMenu, true);
            }
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, 0);
            contextThemeWrapper.getTheme().setTo(themeNewTheme);
            this.f410DjtfZs = contextThemeWrapper;
            TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme);
            this.f409EcrQTnpuWeUzy = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.AppCompatTheme_panelBackground, 0);
            this.f423jtfZsNJMlC = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m459ixm(MenuBuilder menuBuilder) {
            ListMenuPresenter listMenuPresenter;
            MenuBuilder menuBuilder2 = this.f412fZsNJMl;
            if (menuBuilder == menuBuilder2) {
                return;
            }
            if (menuBuilder2 != null) {
                menuBuilder2.m805VOXoBRSAaYb(this.f421YbLdHgwGPDjtfZsN);
            }
            this.f412fZsNJMl = menuBuilder;
            if (menuBuilder == null || (listMenuPresenter = this.f421YbLdHgwGPDjtfZsN) == null) {
                return;
            }
            menuBuilder.m756EcrQTnpuWeUzy(listMenuPresenter);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public MenuView m460zyhKqkFVOX(MenuPresenter.Callback callback) {
            if (this.f412fZsNJMl == null) {
                return null;
            }
            if (this.f421YbLdHgwGPDjtfZsN == null) {
                ListMenuPresenter listMenuPresenter = new ListMenuPresenter(this.f410DjtfZs, androidx.appcompat.R.layout.abc_list_menu_item_layout);
                this.f421YbLdHgwGPDjtfZsN = listMenuPresenter;
                listMenuPresenter.mo708qkFVOXoBRSAaY(callback);
                this.f412fZsNJMl.m756EcrQTnpuWeUzy(this.f421YbLdHgwGPDjtfZsN);
            }
            return this.f421YbLdHgwGPDjtfZsN.m746lCixm(this.f424qkFVOXoBRSAaY);
        }
    }

    public final class PanelMenuPresenterCallback implements MenuPresenter.Callback {
        public PanelMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo430EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
            MenuBuilder menuBuilderMo807jtfZsNJMlC = menuBuilder.mo807jtfZsNJMlC();
            boolean z2 = menuBuilderMo807jtfZsNJMlC != menuBuilder;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                menuBuilder = menuBuilderMo807jtfZsNJMlC;
            }
            PanelFeatureState panelFeatureStateM409JMlC = appCompatDelegateImpl.m409JMlC(menuBuilder);
            if (panelFeatureStateM409JMlC != null) {
                if (!z2) {
                    AppCompatDelegateImpl.this.m393YbLdHgwG(panelFeatureStateM409JMlC, z);
                } else {
                    AppCompatDelegateImpl.this.m403ixm(panelFeatureStateM409JMlC.f420zyhKqkFVOX, panelFeatureStateM409JMlC, menuBuilderMo807jtfZsNJMlC);
                    AppCompatDelegateImpl.this.m393YbLdHgwG(panelFeatureStateM409JMlC, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo431ixm(MenuBuilder menuBuilder) {
            Window.Callback callbackM363fZsNJMlCixm;
            if (menuBuilder != menuBuilder.mo807jtfZsNJMlC()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f353SAaYbLdH || (callbackM363fZsNJMlCixm = appCompatDelegateImpl.m363fZsNJMlCixm()) == null || AppCompatDelegateImpl.this.f381oBRSAaYb) {
                return true;
            }
            callbackM363fZsNJMlCixm.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    public AppCompatDelegateImpl(Activity activity, AppCompatCallback appCompatCallback) {
        this(activity, null, appCompatCallback, activity);
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static Configuration m353EcrQTnpuW(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f = configuration.fontScale;
            float f2 = configuration2.fontScale;
            if (f != f2) {
                configuration3.fontScale = f2;
            }
            int i = configuration.mcc;
            int i2 = configuration2.mcc;
            if (i != i2) {
                configuration3.mcc = i2;
            }
            int i3 = configuration.mnc;
            int i4 = configuration2.mnc;
            if (i3 != i4) {
                configuration3.mnc = i4;
            }
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 24) {
                Api24Impl.m441zyhKqkFVOX(configuration, configuration2, configuration3);
            } else if (!ObjectsCompat.m4736zyhKqkFVOX(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & 192;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 192)) {
                configuration3.screenLayout |= i21 & 192;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & 768;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 768)) {
                configuration3.screenLayout |= i25 & 768;
            }
            if (i5 >= 26) {
                Api26Impl.m442zyhKqkFVOX(configuration, configuration2, configuration3);
            }
            int i26 = configuration.uiMode & 15;
            int i27 = configuration2.uiMode;
            if (i26 != (i27 & 15)) {
                configuration3.uiMode |= i27 & 15;
            }
            int i28 = configuration.uiMode & 48;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 48)) {
                configuration3.uiMode |= i29 & 48;
            }
            int i30 = configuration.screenWidthDp;
            int i31 = configuration2.screenWidthDp;
            if (i30 != i31) {
                configuration3.screenWidthDp = i31;
            }
            int i32 = configuration.screenHeightDp;
            int i33 = configuration2.screenHeightDp;
            if (i32 != i33) {
                configuration3.screenHeightDp = i33;
            }
            int i34 = configuration.smallestScreenWidthDp;
            int i35 = configuration2.smallestScreenWidthDp;
            if (i34 != i35) {
                configuration3.smallestScreenWidthDp = i35;
            }
            int i36 = configuration.densityDpi;
            int i37 = configuration2.densityDpi;
            if (i36 != i37) {
                configuration3.densityDpi = i37;
            }
        }
        return configuration3;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m388Cixm(view, str, context, attributeSet);
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final void m354GPDjtfZsNJMl() {
        if (this.f379tfZsNJMlCixm) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo355EcrQTnpuWeUzy(MenuBuilder menuBuilder) {
        m417fZsNJMl(true);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final Configuration m356vIEcrQTnpuWeU(Context context, int i, LocaleListCompat localeListCompat, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (localeListCompat != null) {
            m370kFVOXoB(configuration2, localeListCompat);
        }
        return configuration2;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public boolean m357yhKqkFVOX() {
        return this.f348LdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m358RSAaYbLdHg() {
        if (this.f379tfZsNJMlCixm) {
            return;
        }
        this.f363YbLdHgwG = m364();
        CharSequence charSequenceM394qkFVOXoB = m394qkFVOXoB();
        if (!TextUtils.isEmpty(charSequenceM394qkFVOXoB)) {
            DecorContentParent decorContentParent = this.f376VOXoBRSAaYb;
            if (decorContentParent != null) {
                decorContentParent.setWindowTitle(charSequenceM394qkFVOXoB);
            } else if (m400qkFVOXoBRSAaY() != null) {
                m400qkFVOXoBRSAaY().mo226ixm(charSequenceM394qkFVOXoB);
            } else {
                TextView textView = this.f331vIEcrQTnpuWeU;
                if (textView != null) {
                    textView.setText(charSequenceM394qkFVOXoB);
                }
            }
        }
        m372zyhKq();
        m384zyhKq(this.f363YbLdHgwG);
        this.f379tfZsNJMlCixm = true;
        PanelFeatureState panelFeatureStateM391xm = m391xm(0, false);
        if (this.f381oBRSAaYb) {
            return;
        }
        if (panelFeatureStateM391xm == null || panelFeatureStateM391xm.f412fZsNJMl == null) {
            m410Cixm(108);
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final boolean m359yhKqkFVOXoB(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.f361Cixm;
        int i = panelFeatureState.f420zyhKqkFVOX;
        if ((i == 0 || i == 108) && this.f376VOXoBRSAaYb != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(androidx.appcompat.R.attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(androidx.appcompat.R.attr.actionBarWidgetTheme, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, 0);
                contextThemeWrapper.getTheme().setTo(themeNewTheme);
                context = contextThemeWrapper;
            }
        }
        MenuBuilder menuBuilder = new MenuBuilder(context);
        menuBuilder.mo781YbLdHgwGPDjtfZsN(this);
        panelFeatureState.m459ixm(menuBuilder);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public Context mo323DjtfZs() {
        return this.f361Cixm;
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final AppCompatActivity m360sNJMl() {
        for (Context baseContext = this.f361Cixm; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final Context m361hKqkFVOXoB() {
        ActionBar actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL();
        Context contextMo219fZsNJMl = actionBarMo345OXoBRSAaYbL != null ? actionBarMo345OXoBRSAaYbL.mo219fZsNJMl() : null;
        return contextMo219fZsNJMl == null ? this.f361Cixm : contextMo219fZsNJMl;
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void m362lCixm(View view) {
        view.setBackgroundColor((ViewCompat.m4953XoBRSAaYbLdHgw(view) & Segment.SIZE) != 0 ? ContextCompat.m4029ixm(this.f361Cixm, androidx.appcompat.R.color.abc_decor_view_status_guard_light) : ContextCompat.m4029ixm(this.f361Cixm, androidx.appcompat.R.color.abc_decor_view_status_guard));
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final Window.Callback m363fZsNJMlCixm() {
        return this.f350XoBRSAaYbLdHgw.getCallback();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public boolean mo324lCixm(int i) {
        int iM398EcrQTnpuWeUzy = m398EcrQTnpuWeUzy(i);
        if (this.f351kFVOXoBRSAaY && iM398EcrQTnpuWeUzy == 108) {
            return false;
        }
        if (this.f353SAaYbLdH && iM398EcrQTnpuWeUzy == 1) {
            this.f353SAaYbLdH = false;
        }
        if (iM398EcrQTnpuWeUzy == 1) {
            m354GPDjtfZsNJMl();
            this.f351kFVOXoBRSAaY = true;
            return true;
        }
        if (iM398EcrQTnpuWeUzy == 2) {
            m354GPDjtfZsNJMl();
            this.f358Cixm = true;
            return true;
        }
        if (iM398EcrQTnpuWeUzy == 5) {
            m354GPDjtfZsNJMl();
            this.f369MlCixm = true;
            return true;
        }
        if (iM398EcrQTnpuWeUzy == 10) {
            m354GPDjtfZsNJMl();
            this.f342Cixm = true;
            return true;
        }
        if (iM398EcrQTnpuWeUzy == 108) {
            m354GPDjtfZsNJMl();
            this.f353SAaYbLdH = true;
            return true;
        }
        if (iM398EcrQTnpuWeUzy != 109) {
            return this.f350XoBRSAaYbLdHgw.requestFeature(iM398EcrQTnpuWeUzy);
        }
        m354GPDjtfZsNJMl();
        this.f367zyhK = true;
        return true;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final AutoNightModeManager m365x30d4d93a(Context context) {
        if (this.f334yhKqkFVOXoB == null) {
            this.f334yhKqkFVOXoB = new AutoBatteryNightModeManager(context);
        }
        return this.f334yhKqkFVOXoB;
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final boolean m366lCixm(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        DecorContentParent decorContentParent;
        DecorContentParent decorContentParent2;
        DecorContentParent decorContentParent3;
        if (this.f381oBRSAaYb) {
            return false;
        }
        if (panelFeatureState.f417qkFVOXoB) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f335hKqkFVOXoB;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            m393YbLdHgwG(panelFeatureState2, false);
        }
        Window.Callback callbackM363fZsNJMlCixm = m363fZsNJMlCixm();
        if (callbackM363fZsNJMlCixm != null) {
            panelFeatureState.f414lCixm = callbackM363fZsNJMlCixm.onCreatePanelView(panelFeatureState.f420zyhKqkFVOX);
        }
        int i = panelFeatureState.f420zyhKqkFVOX;
        boolean z = i == 0 || i == 108;
        if (z && (decorContentParent3 = this.f376VOXoBRSAaYb) != null) {
            decorContentParent3.mo903ixm();
        }
        if (panelFeatureState.f414lCixm == null && (!z || !(m400qkFVOXoBRSAaY() instanceof ToolbarActionBar))) {
            MenuBuilder menuBuilder = panelFeatureState.f412fZsNJMl;
            if (menuBuilder == null || panelFeatureState.f425OXoBRSAaYbL) {
                if (menuBuilder == null && (!m359yhKqkFVOXoB(panelFeatureState) || panelFeatureState.f412fZsNJMl == null)) {
                    return false;
                }
                if (z && this.f376VOXoBRSAaYb != null) {
                    if (this.f360sNJMlCixm == null) {
                        this.f360sNJMlCixm = new ActionMenuPresenterCallback();
                    }
                    this.f376VOXoBRSAaYb.mo906zyhKqkFVOX(panelFeatureState.f412fZsNJMl, this.f360sNJMlCixm);
                }
                panelFeatureState.f412fZsNJMl.m775SAaYbLdH();
                if (!callbackM363fZsNJMlCixm.onCreatePanelMenu(panelFeatureState.f420zyhKqkFVOX, panelFeatureState.f412fZsNJMl)) {
                    panelFeatureState.m459ixm(null);
                    if (z && (decorContentParent = this.f376VOXoBRSAaYb) != null) {
                        decorContentParent.mo906zyhKqkFVOX(null, this.f360sNJMlCixm);
                    }
                    return false;
                }
                panelFeatureState.f425OXoBRSAaYbL = false;
            }
            panelFeatureState.f412fZsNJMl.m775SAaYbLdH();
            Bundle bundle = panelFeatureState.f415DjtfZsNJMl;
            if (bundle != null) {
                panelFeatureState.f412fZsNJMl.m785sNJMlCixm(bundle);
                panelFeatureState.f415DjtfZsNJMl = null;
            }
            if (!callbackM363fZsNJMlCixm.onPreparePanel(0, panelFeatureState.f414lCixm, panelFeatureState.f412fZsNJMl)) {
                if (z && (decorContentParent2 = this.f376VOXoBRSAaYb) != null) {
                    decorContentParent2.mo906zyhKqkFVOX(null, this.f360sNJMlCixm);
                }
                panelFeatureState.f412fZsNJMl.m796MlCixm();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f413EcrQTnpuWeU = z2;
            panelFeatureState.f412fZsNJMl.setQwertyMode(z2);
            panelFeatureState.f412fZsNJMl.m796MlCixm();
        }
        panelFeatureState.f417qkFVOXoB = true;
        panelFeatureState.f422zyhKq = false;
        this.f335hKqkFVOXoB = panelFeatureState;
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public View mo325fZsNJMl(int i) {
        m358RSAaYbLdHg();
        return this.f350XoBRSAaYbLdHgw.findViewById(i);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final boolean m367xb13f1487(boolean z) {
        return m413VOXoBRSAaYb(z, true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public MenuInflater mo326EcrQTnpuWeU() {
        if (this.f343OXoBRS == null) {
            m401sNJMlC();
            ActionBar actionBar = this.f365YbLdHgw;
            this.f343OXoBRS = new SupportMenuInflater(actionBar != null ? actionBar.mo219fZsNJMl() : this.f361Cixm);
        }
        return this.f343OXoBRS;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public boolean m368LdHgwGPDj() {
        boolean z = this.f382jtfZsNJMl;
        this.f382jtfZsNJMl = false;
        PanelFeatureState panelFeatureStateM391xm = m391xm(0, false);
        if (panelFeatureStateM391xm != null && panelFeatureStateM391xm.f416RSAaYbLdHgwGP) {
            if (!z) {
                m393YbLdHgwG(panelFeatureStateM391xm, true);
            }
            return true;
        }
        ActionMode actionMode = this.f357YbLdHgwGPDjtfZsN;
        if (actionMode != null) {
            actionMode.mo549ixm();
            return true;
        }
        ActionBar actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL();
        return actionBarMo345OXoBRSAaYbL != null && actionBarMo345OXoBRSAaYbL.mo231qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public void m369Cixm() {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f378Cixm;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.m5165ixm();
        }
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public void m370kFVOXoB(Configuration configuration, LocaleListCompat localeListCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.m439RSAaYb(configuration, localeListCompat);
        } else {
            configuration.setLocale(localeListCompat.m4554RSAaYb(0));
            configuration.setLayoutDirection(localeListCompat.m4554RSAaYb(0));
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final AutoNightModeManager m371AaYbLdH(Context context) {
        if (this.f380oBRSAaYbLdHgwGPD == null) {
            this.f380oBRSAaYbLdHgwGPD = new AutoTimeNightModeManager(TwilightManager.m511zyhKqkFVOX(context));
        }
        return this.f380oBRSAaYbLdHgwGPD;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final void m372zyhKq() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f363YbLdHgwG.findViewById(R.id.content);
        View decorView = this.f350XoBRSAaYbLdHgw.getDecorView();
        contentFrameLayout.m1232zyhKqkFVOX(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f361Cixm.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i = androidx.appcompat.R.styleable.AppCompatTheme_windowFixedWidthMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i)) {
            typedArrayObtainStyledAttributes.getValue(i, contentFrameLayout.getFixedWidthMajor());
        }
        int i2 = androidx.appcompat.R.styleable.AppCompatTheme_windowFixedWidthMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            typedArrayObtainStyledAttributes.getValue(i2, contentFrameLayout.getFixedWidthMinor());
        }
        int i3 = androidx.appcompat.R.styleable.AppCompatTheme_windowFixedHeightMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            typedArrayObtainStyledAttributes.getValue(i3, contentFrameLayout.getFixedHeightMajor());
        }
        int i4 = androidx.appcompat.R.styleable.AppCompatTheme_windowFixedHeightMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            typedArrayObtainStyledAttributes.getValue(i4, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public void mo327EcrQTnpuWeU(View view) {
        m358RSAaYbLdHg();
        ViewGroup viewGroup = (ViewGroup) this.f363YbLdHgwG.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f352eUzyhK.m448ixm(this.f350XoBRSAaYbLdHgw.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public void mo328VOXoBRSAa(Bundle bundle) {
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public boolean m373fZsNJMlCix(int i, KeyEvent keyEvent) {
        if (i != 4) {
            if (i == 82) {
                m382hKqkFVO(0, keyEvent);
                return true;
            }
        } else if (m368LdHgwGPDj()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m374JMlC(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.f416RSAaYbLdHgwGP || this.f381oBRSAaYb) {
            return;
        }
        if (panelFeatureState.f420zyhKqkFVOX == 0 && (this.f361Cixm.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackM363fZsNJMlCixm = m363fZsNJMlCixm();
        if (callbackM363fZsNJMlCixm != null && !callbackM363fZsNJMlCixm.onMenuOpened(panelFeatureState.f420zyhKqkFVOX, panelFeatureState.f412fZsNJMl)) {
            m393YbLdHgwG(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f361Cixm.getSystemService("window");
        if (windowManager != null && m366lCixm(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.f424qkFVOXoBRSAaY;
            if (viewGroup != null && !panelFeatureState.f426zyhKqkFVOX) {
                View view = panelFeatureState.f414lCixm;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                panelFeatureState.f422zyhKq = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f411RSAaYb, panelFeatureState.f427oBRSAaY, 1002, 8519680, -3);
                layoutParams2.gravity = panelFeatureState.f418ixm;
                layoutParams2.windowAnimations = panelFeatureState.f423jtfZsNJMlC;
                windowManager.addView(panelFeatureState.f424qkFVOXoBRSAaY, layoutParams2);
                panelFeatureState.f416RSAaYbLdHgwGP = true;
                if (panelFeatureState.f420zyhKqkFVOX == 0) {
                    m411DjtfZsNJ();
                }
            }
            if (viewGroup == null) {
                if (!m419oBRSAaYbLdHgwGPD(panelFeatureState) || panelFeatureState.f424qkFVOXoBRSAaY == null) {
                    return;
                }
            } else if (panelFeatureState.f426zyhKqkFVOX && viewGroup.getChildCount() > 0) {
                panelFeatureState.f424qkFVOXoBRSAaY.removeAllViews();
            }
            if (!m389HgwGPDjtf(panelFeatureState) || !panelFeatureState.m457EcrQTnpuWeUzy()) {
                panelFeatureState.f426zyhKqkFVOX = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = panelFeatureState.f419puWeUzyhK.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            panelFeatureState.f424qkFVOXoBRSAaY.setBackgroundResource(panelFeatureState.f409EcrQTnpuWeUzy);
            ViewParent parent = panelFeatureState.f419puWeUzyhK.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(panelFeatureState.f419puWeUzyhK);
            }
            panelFeatureState.f424qkFVOXoBRSAaY.addView(panelFeatureState.f419puWeUzyhK, layoutParams3);
            if (!panelFeatureState.f419puWeUzyhK.hasFocus()) {
                panelFeatureState.f419puWeUzyhK.requestFocus();
            }
            i = -2;
            panelFeatureState.f422zyhKq = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i, -2, panelFeatureState.f411RSAaYb, panelFeatureState.f427oBRSAaY, 1002, 8519680, -3);
            layoutParams4.gravity = panelFeatureState.f418ixm;
            layoutParams4.windowAnimations = panelFeatureState.f423jtfZsNJMlC;
            windowManager.addView(panelFeatureState.f424qkFVOXoBRSAaY, layoutParams4);
            panelFeatureState.f416RSAaYbLdHgwGP = true;
            if (panelFeatureState.f420zyhKqkFVOX == 0) {
                m411DjtfZsNJ();
            }
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m375LdHgwGPDjtfZ() {
        AutoNightModeManager autoNightModeManager = this.f380oBRSAaYbLdHgwGPD;
        if (autoNightModeManager != null) {
            autoNightModeManager.m453zyhKqkFVOX();
        }
        AutoNightModeManager autoNightModeManager2 = this.f334yhKqkFVOXoB;
        if (autoNightModeManager2 != null) {
            autoNightModeManager2.m453zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public boolean m376puWeUzyh(int i, KeyEvent keyEvent) {
        ActionBar actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL();
        if (actionBarMo345OXoBRSAaYbL != null && actionBarMo345OXoBRSAaYbL.mo229zyhKq(i, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f335hKqkFVOXoB;
        if (panelFeatureState != null && m378tfZsNJ(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.f335hKqkFVOXoB;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f422zyhKq = true;
            }
            return true;
        }
        if (this.f335hKqkFVOXoB == null) {
            PanelFeatureState panelFeatureStateM391xm = m391xm(0, true);
            m366lCixm(panelFeatureStateM391xm, keyEvent);
            boolean zM378tfZsNJ = m378tfZsNJ(panelFeatureStateM391xm, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateM391xm.f417qkFVOXoB = false;
            if (zM378tfZsNJ) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public void mo329RSAaY() {
        m413VOXoBRSAaYb(true, false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public void mo330XoBRSAaYbLdHgw(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.mo330XoBRSAaYbLdHgw(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f354hKqkFVO;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f366EcrQTnpuWeUzyhK) != null) {
            Api33Impl.m444ixm(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f366EcrQTnpuWeUzyhK = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f346EcrQTnpuWeU;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f354hKqkFVO = onBackInvokedDispatcher;
            } else {
                this.f354hKqkFVO = Api33Impl.m445zyhKqkFVOX((Activity) this.f346EcrQTnpuWeU);
            }
        } else {
            this.f354hKqkFVO = onBackInvokedDispatcher;
        }
        m411DjtfZsNJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final void m377NJMlC(Configuration configuration) {
        Activity activity = (Activity) this.f346EcrQTnpuWeU;
        if (activity instanceof LifecycleOwner) {
            if (((LifecycleOwner) activity).mo30zyhKqkFVOX().getState().m7087oBRSAaY(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f344AaYbLdH || this.f381oBRSAaYb) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final boolean m378tfZsNJ(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent, int i2) {
        MenuBuilder menuBuilder;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f417qkFVOXoB || m366lCixm(panelFeatureState, keyEvent)) && (menuBuilder = panelFeatureState.f412fZsNJMl) != null) {
            zPerformShortcut = menuBuilder.performShortcut(i, keyEvent, i2);
        }
        if (zPerformShortcut && (i2 & 1) == 0 && this.f376VOXoBRSAaYb == null) {
            m393YbLdHgwG(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m379kFVOXoBRSAaY() {
        if (this.f350XoBRSAaYbLdHgw == null) {
            Object obj = this.f346EcrQTnpuWeU;
            if (obj instanceof Activity) {
                m386YbLdHgwGPDjtfZsN(((Activity) obj).getWindow());
            }
        }
        if (this.f350XoBRSAaYbLdHgw == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public void mo331eUzyhK(int i) {
        this.f336fZsNJMlCixm = i;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean m380SAaYbLdH(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f346EcrQTnpuWeU;
        if (((obj instanceof KeyEventDispatcher.Component) || (obj instanceof AppCompatDialog)) && (decorView = this.f350XoBRSAaYbLdHgw.getDecorView()) != null && KeyEventDispatcher.m4837RSAaYb(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f352eUzyhK.m446EcrQTnpuWeUzy(this.f350XoBRSAaYbLdHgw.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m406HgwGPDjtfZsNJMl(keyCode, keyEvent) : m373fZsNJMlCix(keyCode, keyEvent);
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public void m381TnpuWeUzyhK(LocaleListCompat localeListCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.m440ixm(localeListCompat);
        } else {
            Locale.setDefault(localeListCompat.m4554RSAaYb(0));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public void mo332ZsNJMlCixm(int i) {
        m358RSAaYbLdHg();
        ViewGroup viewGroup = (ViewGroup) this.f363YbLdHgwG.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f361Cixm).inflate(i, viewGroup);
        this.f352eUzyhK.m448ixm(this.f350XoBRSAaYbLdHgw.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final boolean m382hKqkFVO(int i, KeyEvent keyEvent) {
        boolean zM366lCixm;
        DecorContentParent decorContentParent;
        if (this.f357YbLdHgwGPDjtfZsN != null) {
            return false;
        }
        boolean zMo911jtfZsNJMlC = true;
        PanelFeatureState panelFeatureStateM391xm = m391xm(i, true);
        if (i != 0 || (decorContentParent = this.f376VOXoBRSAaYb) == null || !decorContentParent.mo891RSAaYb() || ViewConfiguration.get(this.f361Cixm).hasPermanentMenuKey()) {
            boolean z = panelFeatureStateM391xm.f416RSAaYbLdHgwGP;
            if (z || panelFeatureStateM391xm.f422zyhKq) {
                m393YbLdHgwG(panelFeatureStateM391xm, true);
                zMo911jtfZsNJMlC = z;
            } else if (panelFeatureStateM391xm.f417qkFVOXoB) {
                if (panelFeatureStateM391xm.f425OXoBRSAaYbL) {
                    panelFeatureStateM391xm.f417qkFVOXoB = false;
                    zM366lCixm = m366lCixm(panelFeatureStateM391xm, keyEvent);
                } else {
                    zM366lCixm = true;
                }
                if (zM366lCixm) {
                    m374JMlC(panelFeatureStateM391xm, keyEvent);
                } else {
                    zMo911jtfZsNJMlC = false;
                }
            } else {
                zMo911jtfZsNJMlC = false;
            }
        } else if (this.f376VOXoBRSAaYb.mo889EcrQTnpuWeUzy()) {
            zMo911jtfZsNJMlC = this.f376VOXoBRSAaYb.mo911jtfZsNJMlC();
        } else if (this.f381oBRSAaYb || !m366lCixm(panelFeatureStateM391xm, keyEvent)) {
            zMo911jtfZsNJMlC = false;
        } else {
            zMo911jtfZsNJMlC = this.f376VOXoBRSAaYb.mo913qkFVOXoBRSAaY();
        }
        if (zMo911jtfZsNJMlC) {
            AudioManager audioManager = (AudioManager) this.f361Cixm.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zMo911jtfZsNJMlC;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zMo911jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final boolean m383XoBRSAaYbLdH(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f350XoBRSAaYbLdHgw.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public void mo333sNJMlCixm(Bundle bundle) {
        String strM3620ixm;
        this.f339x30d4d93a = true;
        m367xb13f1487(false);
        m379kFVOXoBRSAaY();
        Object obj = this.f346EcrQTnpuWeU;
        if (obj instanceof Activity) {
            try {
                strM3620ixm = NavUtils.m3620ixm((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strM3620ixm = null;
            }
            if (strM3620ixm != null) {
                ActionBar actionBarM400qkFVOXoBRSAaY = m400qkFVOXoBRSAaY();
                if (actionBarM400qkFVOXoBRSAaY == null) {
                    this.f341LdHgwGPDj = true;
                } else {
                    actionBarM400qkFVOXoBRSAaY.mo233zyhKqkFVOX(true);
                }
            }
            AppCompatDelegate.m310RSAaYb(this);
        }
        this.f362xm = new Configuration(this.f361Cixm.getResources().getConfiguration());
        this.f344AaYbLdH = true;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public void m384zyhKq(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo334DjtfZsNJMl() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f361Cixm);
        if (layoutInflaterFrom.getFactory() == null) {
            LayoutInflaterCompat.m4842zyhKqkFVOX(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final int m385x6428a58a() {
        int i = this.f364qkFVOXoB;
        return i != -100 ? i : AppCompatDelegate.m316qkFVOXoB();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public final void mo335OXoBRSAa(CharSequence charSequence) {
        this.f340xb13f1487 = charSequence;
        DecorContentParent decorContentParent = this.f376VOXoBRSAaYb;
        if (decorContentParent != null) {
            decorContentParent.setWindowTitle(charSequence);
            return;
        }
        if (m400qkFVOXoBRSAaY() != null) {
            m400qkFVOXoBRSAaY().mo226ixm(charSequence);
            return;
        }
        TextView textView = this.f331vIEcrQTnpuWeU;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m386YbLdHgwGPDjtfZsN(Window window) {
        if (this.f350XoBRSAaYbLdHgw != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof AppCompatWindowCallback) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        AppCompatWindowCallback appCompatWindowCallback = new AppCompatWindowCallback(callback);
        this.f352eUzyhK = appCompatWindowCallback;
        window.setCallback(appCompatWindowCallback);
        TintTypedArray tintTypedArrayM1519lCixm = TintTypedArray.m1519lCixm(this.f361Cixm, null, f327JMlC);
        Drawable drawableM1533puWeUzyhK = tintTypedArrayM1519lCixm.m1533puWeUzyhK(0);
        if (drawableM1533puWeUzyhK != null) {
            window.setBackgroundDrawable(drawableM1533puWeUzyhK);
        }
        tintTypedArrayM1519lCixm.m1537AaYbLdHgwGPDjtfZ();
        this.f350XoBRSAaYbLdHgw = window;
        if (Build.VERSION.SDK_INT < 33 || this.f354hKqkFVO != null) {
            return;
        }
        mo330XoBRSAaYbLdHgw(null);
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public ActionMode m387RSAaYbLdHgwGPDjt(ActionMode.Callback callback) {
        AppCompatCallback appCompatCallback;
        if (callback == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        ActionMode actionMode = this.f357YbLdHgwGPDjtfZsN;
        if (actionMode != null) {
            actionMode.mo549ixm();
        }
        ActionModeCallbackWrapperV9 actionModeCallbackWrapperV9 = new ActionModeCallbackWrapperV9(callback);
        ActionBar actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL();
        if (actionBarMo345OXoBRSAaYbL != null) {
            ActionMode actionModeMo222lCixm = actionBarMo345OXoBRSAaYbL.mo222lCixm(actionModeCallbackWrapperV9);
            this.f357YbLdHgwGPDjtfZsN = actionModeMo222lCixm;
            if (actionModeMo222lCixm != null && (appCompatCallback = this.f356OXoBRSAa) != null) {
                appCompatCallback.mo304jtfZsNJMlC(actionModeMo222lCixm);
            }
        }
        if (this.f357YbLdHgwGPDjtfZsN == null) {
            this.f357YbLdHgwGPDjtfZsN = m405(actionModeCallbackWrapperV9);
        }
        m411DjtfZsNJ();
        return this.f357YbLdHgwGPDjtfZsN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public View m388Cixm(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        if (this.f349puWeUzyh == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f361Cixm.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme);
            String string = typedArrayObtainStyledAttributes.getString(androidx.appcompat.R.styleable.AppCompatTheme_viewInflaterClass);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f349puWeUzyh = new AppCompatViewInflater();
            } else {
                try {
                    this.f349puWeUzyh = (AppCompatViewInflater) this.f361Cixm.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f349puWeUzyh = new AppCompatViewInflater();
                }
            }
        }
        boolean z2 = f328zyhKq;
        boolean zM383XoBRSAaYbLdH = false;
        if (z2) {
            if (this.f347fZsNJMlCix == null) {
                this.f347fZsNJMlCix = new LayoutIncludeDetector();
            }
            if (this.f347fZsNJMlCix.m500zyhKqkFVOX(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zM383XoBRSAaYbLdH = m383XoBRSAaYbLdH((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zM383XoBRSAaYbLdH = true;
                }
                z = zM383XoBRSAaYbLdH;
            }
        } else {
            z = zM383XoBRSAaYbLdH;
        }
        return this.f349puWeUzyh.m491OXoBRSAaYbL(view, str, context, attributeSet, z, z2, true, VectorEnabledTintResources.m1627ixm());
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final boolean m389HgwGPDjtf(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f414lCixm;
        if (view != null) {
            panelFeatureState.f419puWeUzyhK = view;
            return true;
        }
        if (panelFeatureState.f412fZsNJMl == null) {
            return false;
        }
        if (this.f345zyhKq == null) {
            this.f345zyhKq = new PanelMenuPresenterCallback();
        }
        View view2 = (View) panelFeatureState.m460zyhKqkFVOX(this.f345zyhKq);
        panelFeatureState.f419puWeUzyhK = view2;
        return view2 != null;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean m390sNJMlCixm() {
        return m367xb13f1487(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public void mo336Cixm(View view, ViewGroup.LayoutParams layoutParams) {
        m358RSAaYbLdHg();
        ViewGroup viewGroup = (ViewGroup) this.f363YbLdHgwG.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f352eUzyhK.m448ixm(this.f350XoBRSAaYbLdHgw.getCallback());
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public PanelFeatureState m391xm(int i, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.f337EcrQTnpuW;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f337EcrQTnpuW = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i);
        panelFeatureStateArr[i] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo337ixm() {
        if (m400qkFVOXoBRSAaY() == null || mo345OXoBRSAaYbL().mo228YbLdHgwGPDjtfZsN()) {
            return;
        }
        m410Cixm(0);
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public boolean m392qkFVOXoBRSAaY() {
        if (this.f354hKqkFVO == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateM391xm = m391xm(0, false);
        return (panelFeatureStateM391xm != null && panelFeatureStateM391xm.f416RSAaYbLdHgwGP) || this.f357YbLdHgwGPDjtfZsN != null;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo338EcrQTnpuWeUz() {
        ActionBar actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL();
        if (actionBarMo345OXoBRSAaYbL != null) {
            actionBarMo345OXoBRSAaYbL.mo223DjtfZsNJMl(true);
        }
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void m393YbLdHgwG(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        DecorContentParent decorContentParent;
        if (z && panelFeatureState.f420zyhKqkFVOX == 0 && (decorContentParent = this.f376VOXoBRSAaYb) != null && decorContentParent.mo889EcrQTnpuWeUzy()) {
            m415Cixm(panelFeatureState.f412fZsNJMl);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f361Cixm.getSystemService("window");
        if (windowManager != null && panelFeatureState.f416RSAaYbLdHgwGP && (viewGroup = panelFeatureState.f424qkFVOXoBRSAaY) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                m403ixm(panelFeatureState.f420zyhKqkFVOX, panelFeatureState, null);
            }
        }
        panelFeatureState.f417qkFVOXoB = false;
        panelFeatureState.f422zyhKq = false;
        panelFeatureState.f416RSAaYbLdHgwGP = false;
        panelFeatureState.f419puWeUzyhK = null;
        panelFeatureState.f426zyhKqkFVOX = true;
        if (this.f335hKqkFVOXoB == panelFeatureState) {
            this.f335hKqkFVOXoB = null;
        }
        if (panelFeatureState.f420zyhKqkFVOX == 0) {
            m411DjtfZsNJ();
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final CharSequence m394qkFVOXoB() {
        Object obj = this.f346EcrQTnpuWeU;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f340xb13f1487;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public void m395EcrQTnpuWeUzyhK(int i) {
        ActionBar actionBarMo345OXoBRSAaYbL;
        if (i != 108 || (actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL()) == null) {
            return;
        }
        actionBarMo345OXoBRSAaYbL.mo227puWeUzyhK(true);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo396zyhKqkFVOX(MenuBuilder menuBuilder, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateM409JMlC;
        Window.Callback callbackM363fZsNJMlCixm = m363fZsNJMlCixm();
        if (callbackM363fZsNJMlCixm == null || this.f381oBRSAaYb || (panelFeatureStateM409JMlC = m409JMlC(menuBuilder.mo807jtfZsNJMlC())) == null) {
            return false;
        }
        return callbackM363fZsNJMlCixm.onMenuItemSelected(panelFeatureStateM409JMlC.f420zyhKqkFVOX, menuItem);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public void m397zyhK(int i) {
        PanelFeatureState panelFeatureStateM391xm;
        PanelFeatureState panelFeatureStateM391xm2 = m391xm(i, true);
        if (panelFeatureStateM391xm2.f412fZsNJMl != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateM391xm2.f412fZsNJMl.m767zyhKq(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateM391xm2.f415DjtfZsNJMl = bundle;
            }
            panelFeatureStateM391xm2.f412fZsNJMl.m775SAaYbLdH();
            panelFeatureStateM391xm2.f412fZsNJMl.clear();
        }
        panelFeatureStateM391xm2.f425OXoBRSAaYbL = true;
        panelFeatureStateM391xm2.f426zyhKqkFVOX = true;
        if ((i != 108 && i != 0) || this.f376VOXoBRSAaYb == null || (panelFeatureStateM391xm = m391xm(0, false)) == null) {
            return;
        }
        panelFeatureStateM391xm.f417qkFVOXoB = false;
        m366lCixm(panelFeatureStateM391xm, null);
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final int m398EcrQTnpuWeUzy(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i != 9) {
            return i;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final boolean m399npuWeUzy() {
        ViewGroup viewGroup;
        return this.f379tfZsNJMlCixm && (viewGroup = this.f363YbLdHgwG) != null && viewGroup.isLaidOut();
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final ActionBar m400qkFVOXoBRSAaY() {
        return this.f365YbLdHgw;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m401sNJMlC() {
        m358RSAaYbLdHg();
        if (this.f353SAaYbLdH && this.f365YbLdHgw == null) {
            Object obj = this.f346EcrQTnpuWeU;
            if (obj instanceof Activity) {
                this.f365YbLdHgw = new WindowDecorActionBar((Activity) this.f346EcrQTnpuWeU, this.f367zyhK);
            } else if (obj instanceof Dialog) {
                this.f365YbLdHgw = new WindowDecorActionBar((Dialog) this.f346EcrQTnpuWeU);
            }
            ActionBar actionBar = this.f365YbLdHgw;
            if (actionBar != null) {
                actionBar.mo233zyhKqkFVOX(this.f341LdHgwGPDj);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public void mo339LdHgwGPDjtfZsNJM() {
        ActionBar actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL();
        if (actionBarMo345OXoBRSAaYbL != null) {
            actionBarMo345OXoBRSAaYbL.mo223DjtfZsNJMl(false);
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m402MlCixm() {
        MenuBuilder menuBuilder;
        DecorContentParent decorContentParent = this.f376VOXoBRSAaYb;
        if (decorContentParent != null) {
            decorContentParent.mo894lCixm();
        }
        if (this.f355x6428a58a != null) {
            this.f350XoBRSAaYbLdHgw.getDecorView().removeCallbacks(this.f370ixm);
            if (this.f355x6428a58a.isShowing()) {
                try {
                    this.f355x6428a58a.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f355x6428a58a = null;
        }
        m369Cixm();
        PanelFeatureState panelFeatureStateM391xm = m391xm(0, false);
        if (panelFeatureStateM391xm == null || (menuBuilder = panelFeatureStateM391xm.f412fZsNJMl) == null) {
            return;
        }
        menuBuilder.close();
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m403ixm(int i, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f337EcrQTnpuW;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f412fZsNJMl;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f416RSAaYbLdHgwGP) && !this.f381oBRSAaYb) {
            this.f352eUzyhK.m447RSAaYb(this.f350XoBRSAaYbLdHgw.getCallback(), i, menu);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public int mo340zyhKq() {
        return this.f364qkFVOXoB;
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final boolean m404Cixm(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateM391xm = m391xm(i, true);
        if (panelFeatureStateM391xm.f416RSAaYbLdHgwGP) {
            return false;
        }
        return m366lCixm(panelFeatureStateM391xm, keyEvent);
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public ActionMode m405(ActionMode.Callback callback) {
        ActionMode actionModeMo307zyhKqkFVOX;
        Context contextThemeWrapper;
        AppCompatCallback appCompatCallback;
        m369Cixm();
        ActionMode actionMode = this.f357YbLdHgwGPDjtfZsN;
        if (actionMode != null) {
            actionMode.mo549ixm();
        }
        if (!(callback instanceof ActionModeCallbackWrapperV9)) {
            callback = new ActionModeCallbackWrapperV9(callback);
        }
        AppCompatCallback appCompatCallback2 = this.f356OXoBRSAa;
        if (appCompatCallback2 == null || this.f381oBRSAaYb) {
            actionModeMo307zyhKqkFVOX = null;
        } else {
            try {
                actionModeMo307zyhKqkFVOX = appCompatCallback2.mo307zyhKqkFVOX(callback);
            } catch (AbstractMethodError unused) {
                actionModeMo307zyhKqkFVOX = null;
            }
        }
        if (actionModeMo307zyhKqkFVOX != null) {
            this.f357YbLdHgwGPDjtfZsN = actionModeMo307zyhKqkFVOX;
        } else {
            if (this.f377Cixm == null) {
                if (this.f333RSAaYbLdHg) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f361Cixm.getTheme();
                    theme.resolveAttribute(androidx.appcompat.R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f361Cixm.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        contextThemeWrapper = new ContextThemeWrapper(this.f361Cixm, 0);
                        contextThemeWrapper.getTheme().setTo(themeNewTheme);
                    } else {
                        contextThemeWrapper = this.f361Cixm;
                    }
                    this.f377Cixm = new ActionBarContextView(contextThemeWrapper);
                    PopupWindow popupWindow = new PopupWindow(contextThemeWrapper, (AttributeSet) null, androidx.appcompat.R.attr.actionModePopupWindowStyle);
                    this.f355x6428a58a = popupWindow;
                    PopupWindowCompat.m5645EcrQTnpuWeUzy(popupWindow, 2);
                    this.f355x6428a58a.setContentView(this.f377Cixm);
                    this.f355x6428a58a.setWidth(-1);
                    contextThemeWrapper.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarSize, typedValue, true);
                    this.f377Cixm.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, contextThemeWrapper.getResources().getDisplayMetrics()));
                    this.f355x6428a58a.setHeight(-2);
                    this.f370ixm = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6
                        @Override // java.lang.Runnable
                        public void run() {
                            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                            appCompatDelegateImpl.f355x6428a58a.showAtLocation(appCompatDelegateImpl.f377Cixm, 55, 0, 0);
                            AppCompatDelegateImpl.this.m369Cixm();
                            if (!AppCompatDelegateImpl.this.m399npuWeUzy()) {
                                AppCompatDelegateImpl.this.f377Cixm.setAlpha(1.0f);
                                AppCompatDelegateImpl.this.f377Cixm.setVisibility(0);
                            } else {
                                AppCompatDelegateImpl.this.f377Cixm.setAlpha(0.0f);
                                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                                appCompatDelegateImpl2.f378Cixm = ViewCompat.m4996oBRSAaY(appCompatDelegateImpl2.f377Cixm).m5160EcrQTnpuWeUzy(1.0f);
                                AppCompatDelegateImpl.this.f378Cixm.m5169qkFVOXoBRSAaY(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6.1
                                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                                    public void mo427EcrQTnpuWeUzy(View view) {
                                        AppCompatDelegateImpl.this.f377Cixm.setAlpha(1.0f);
                                        AppCompatDelegateImpl.this.f378Cixm.m5169qkFVOXoBRSAaY(null);
                                        AppCompatDelegateImpl.this.f378Cixm = null;
                                    }

                                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
                                    public void mo428ixm(View view) {
                                        AppCompatDelegateImpl.this.f377Cixm.setVisibility(0);
                                    }
                                });
                            }
                        }
                    };
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f363YbLdHgwG.findViewById(androidx.appcompat.R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m361hKqkFVOXoB()));
                        this.f377Cixm = (ActionBarContextView) viewStubCompat.m1628zyhKqkFVOX();
                    }
                }
            }
            if (this.f377Cixm != null) {
                m369Cixm();
                this.f377Cixm.m884DjtfZs();
                StandaloneActionMode standaloneActionMode = new StandaloneActionMode(this.f377Cixm.getContext(), this.f377Cixm, callback, this.f355x6428a58a == null);
                if (callback.mo432EcrQTnpuWeUzy(standaloneActionMode, standaloneActionMode.mo556oBRSAaY())) {
                    standaloneActionMode.mo550YbLdHgwGPDjtfZsN();
                    this.f377Cixm.m886lCixm(standaloneActionMode);
                    this.f357YbLdHgwGPDjtfZsN = standaloneActionMode;
                    if (m399npuWeUzy()) {
                        this.f377Cixm.setAlpha(0.0f);
                        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatM5160EcrQTnpuWeUzy = ViewCompat.m4996oBRSAaY(this.f377Cixm).m5160EcrQTnpuWeUzy(1.0f);
                        this.f378Cixm = viewPropertyAnimatorCompatM5160EcrQTnpuWeUzy;
                        viewPropertyAnimatorCompatM5160EcrQTnpuWeUzy.m5169qkFVOXoBRSAaY(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.7
                            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                            public void mo427EcrQTnpuWeUzy(View view) {
                                AppCompatDelegateImpl.this.f377Cixm.setAlpha(1.0f);
                                AppCompatDelegateImpl.this.f378Cixm.m5169qkFVOXoBRSAaY(null);
                                AppCompatDelegateImpl.this.f378Cixm = null;
                            }

                            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
                            public void mo428ixm(View view) {
                                AppCompatDelegateImpl.this.f377Cixm.setVisibility(0);
                                if (AppCompatDelegateImpl.this.f377Cixm.getParent() instanceof View) {
                                    ViewCompat.m4980zyhK((View) AppCompatDelegateImpl.this.f377Cixm.getParent());
                                }
                            }
                        });
                    } else {
                        this.f377Cixm.setAlpha(1.0f);
                        this.f377Cixm.setVisibility(0);
                        if (this.f377Cixm.getParent() instanceof View) {
                            ViewCompat.m4980zyhK((View) this.f377Cixm.getParent());
                        }
                    }
                    if (this.f355x6428a58a != null) {
                        this.f350XoBRSAaYbLdHgw.getDecorView().post(this.f370ixm);
                    }
                } else {
                    this.f357YbLdHgwGPDjtfZsN = null;
                }
            }
        }
        ActionMode actionMode2 = this.f357YbLdHgwGPDjtfZsN;
        if (actionMode2 != null && (appCompatCallback = this.f356OXoBRSAa) != null) {
            appCompatCallback.mo304jtfZsNJMlC(actionMode2);
        }
        m411DjtfZsNJ();
        return this.f357YbLdHgwGPDjtfZsN;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public void mo341AaYbLdHgwGPDjtfZ() {
        if (this.f346EcrQTnpuWeU instanceof Activity) {
            AppCompatDelegate.m322jtfZsNJMlC(this);
        }
        if (this.f374Cixm) {
            this.f350XoBRSAaYbLdHgw.getDecorView().removeCallbacks(this.f375bLdHgwGPDjtfZs);
        }
        this.f381oBRSAaYb = true;
        if (this.f364qkFVOXoB != -100) {
            Object obj = this.f346EcrQTnpuWeU;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f330x9b5a29ab.put(this.f346EcrQTnpuWeU.getClass().getName(), Integer.valueOf(this.f364qkFVOXoB));
            } else {
                f330x9b5a29ab.remove(this.f346EcrQTnpuWeU.getClass().getName());
            }
        } else {
            f330x9b5a29ab.remove(this.f346EcrQTnpuWeU.getClass().getName());
        }
        ActionBar actionBar = this.f365YbLdHgw;
        if (actionBar != null) {
            actionBar.mo225qkFVOXoB();
        }
        m375LdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public boolean m406HgwGPDjtfZsNJMl(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.f382jtfZsNJMl = (keyEvent.getFlags() & 128) != 0;
        } else if (i == 82) {
            m404Cixm(0, keyEvent);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final boolean m407sNJMlCixm(int i, LocaleListCompat localeListCompat, boolean z) {
        boolean z2;
        Configuration configurationM356vIEcrQTnpuWeU = m356vIEcrQTnpuWeU(this.f361Cixm, i, localeListCompat, null, false);
        int iM421jtfZsNJMl = m421jtfZsNJMl(this.f361Cixm);
        Configuration configuration = this.f362xm;
        if (configuration == null) {
            configuration = this.f361Cixm.getResources().getConfiguration();
        }
        int i2 = configuration.uiMode & 48;
        int i3 = configurationM356vIEcrQTnpuWeU.uiMode & 48;
        LocaleListCompat localeListCompatM420oBRSAaYb = m420oBRSAaYb(configuration);
        LocaleListCompat localeListCompatM420oBRSAaYb2 = localeListCompat == null ? null : m420oBRSAaYb(configurationM356vIEcrQTnpuWeU);
        int i4 = i2 != i3 ? 512 : 0;
        if (localeListCompatM420oBRSAaYb2 != null && !localeListCompatM420oBRSAaYb.equals(localeListCompatM420oBRSAaYb2)) {
            i4 |= 8196;
        }
        boolean z3 = true;
        if (((~iM421jtfZsNJMl) & i4) != 0 && z && this.f339x30d4d93a && (f329qkFVOXoBRSAaY || this.f344AaYbLdH)) {
            Object obj = this.f346EcrQTnpuWeU;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z2 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i4 & Segment.SIZE) != 0) {
                    ((Activity) this.f346EcrQTnpuWeU).getWindow().getDecorView().setLayoutDirection(configurationM356vIEcrQTnpuWeU.getLayoutDirection());
                }
                ActivityCompat.m3525zyhKqkFVOX((Activity) this.f346EcrQTnpuWeU);
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2 || i4 == 0) {
            z3 = z2;
        } else {
            m408sNJMlCi(i3, localeListCompatM420oBRSAaYb2, (i4 & iM421jtfZsNJMl) == i4, null);
        }
        if (z3) {
            Object obj2 = this.f346EcrQTnpuWeU;
            if (obj2 instanceof AppCompatActivity) {
                if ((i4 & 512) != 0) {
                    ((AppCompatActivity) obj2).m298SAaYbLdH(i);
                }
                if ((i4 & 4) != 0) {
                    ((AppCompatActivity) this.f346EcrQTnpuWeU).m303MlCixm(localeListCompat);
                }
            }
        }
        if (localeListCompatM420oBRSAaYb2 != null) {
            m381TnpuWeUzyhK(m420oBRSAaYb(this.f361Cixm.getResources().getConfiguration()));
        }
        return z3;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo343xm(Configuration configuration) {
        ActionBar actionBarMo345OXoBRSAaYbL;
        if (this.f353SAaYbLdH && this.f379tfZsNJMlCixm && (actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL()) != null) {
            actionBarMo345OXoBRSAaYbL.mo218DjtfZs(configuration);
        }
        AppCompatDrawableManager.m1031EcrQTnpuWeUzy().m1039qkFVOXoBRSAaY(this.f361Cixm);
        this.f362xm = new Configuration(this.f361Cixm.getResources().getConfiguration());
        m413VOXoBRSAaYb(false, false);
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final void m408sNJMlCi(int i, LocaleListCompat localeListCompat, boolean z, Configuration configuration) {
        Resources resources = this.f361Cixm.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        if (localeListCompat != null) {
            m370kFVOXoB(configuration2, localeListCompat);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            ResourcesFlusher.m506zyhKqkFVOX(resources);
        }
        int i2 = this.f336fZsNJMlCixm;
        if (i2 != 0) {
            this.f361Cixm.setTheme(i2);
            this.f361Cixm.getTheme().applyStyle(this.f336fZsNJMlCixm, true);
        }
        if (z && (this.f346EcrQTnpuWeU instanceof Activity)) {
            m377NJMlC(configuration2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public Context mo344qkFVOXoBRSAaY(Context context) {
        Context context2;
        this.f339x30d4d93a = true;
        int iM412bLdHgwGPDjtfZs = m412bLdHgwGPDjtfZs(context, m385x6428a58a());
        if (AppCompatDelegate.m314lCixm(context)) {
            AppCompatDelegate.m311OXoBRS(context);
        }
        LocaleListCompat localeListCompatM414Cixm = m414Cixm(context);
        if (context instanceof android.view.ContextThemeWrapper) {
            context2 = context;
            try {
                ((android.view.ContextThemeWrapper) context2).applyOverrideConfiguration(m356vIEcrQTnpuWeU(context2, iM412bLdHgwGPDjtfZs, localeListCompatM414Cixm, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context2).m649zyhKqkFVOX(m356vIEcrQTnpuWeU(context2, iM412bLdHgwGPDjtfZs, localeListCompatM414Cixm, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f329qkFVOXoBRSAaY) {
            return super.mo344qkFVOXoBRSAaY(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationM356vIEcrQTnpuWeU = m356vIEcrQTnpuWeU(context2, iM412bLdHgwGPDjtfZs, localeListCompatM414Cixm, !configuration2.equals(configuration3) ? m353EcrQTnpuW(configuration2, configuration3) : null, true);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context2, androidx.appcompat.R.style.Theme_AppCompat_Empty);
        contextThemeWrapper.m649zyhKqkFVOX(configurationM356vIEcrQTnpuWeU);
        try {
            if (context2.getTheme() != null) {
                ResourcesCompat.ThemeCompat.m4190zyhKqkFVOX(contextThemeWrapper.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.mo344qkFVOXoBRSAaY(contextThemeWrapper);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public ActionBar mo345OXoBRSAaYbL() {
        m401sNJMlC();
        return this.f365YbLdHgw;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public PanelFeatureState m409JMlC(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f337EcrQTnpuW;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i = 0; i < length; i++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
            if (panelFeatureState != null && panelFeatureState.f412fZsNJMl == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m410Cixm(int i) {
        this.f332yhKqkFVOX = (1 << i) | this.f332yhKqkFVOX;
        if (this.f374Cixm) {
            return;
        }
        ViewCompat.m4928vIEcrQTnpuWeU(this.f350XoBRSAaYbLdHgw.getDecorView(), this.f375bLdHgwGPDjtfZs);
        this.f374Cixm = true;
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public void m411DjtfZsNJ() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zM392qkFVOXoBRSAaY = m392qkFVOXoBRSAaY();
            if (zM392qkFVOXoBRSAaY && this.f366EcrQTnpuWeUzyhK == null) {
                this.f366EcrQTnpuWeUzyhK = Api33Impl.m443EcrQTnpuWeUzy(this.f354hKqkFVO, this);
            } else {
                if (zM392qkFVOXoBRSAaY || (onBackInvokedCallback = this.f366EcrQTnpuWeUzyhK) == null) {
                    return;
                }
                Api33Impl.m444ixm(this.f354hKqkFVO, onBackInvokedCallback);
                this.f366EcrQTnpuWeUzyhK = null;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo346oBRSAaY(View view, ViewGroup.LayoutParams layoutParams) {
        m358RSAaYbLdHg();
        ((ViewGroup) this.f363YbLdHgwG.findViewById(R.id.content)).addView(view, layoutParams);
        this.f352eUzyhK.m448ixm(this.f350XoBRSAaYbLdHgw.getCallback());
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean m413VOXoBRSAaYb(boolean z, boolean z2) {
        if (this.f381oBRSAaYb) {
            return false;
        }
        int iM385x6428a58a = m385x6428a58a();
        int iM412bLdHgwGPDjtfZs = m412bLdHgwGPDjtfZs(this.f361Cixm, iM385x6428a58a);
        LocaleListCompat localeListCompatM414Cixm = Build.VERSION.SDK_INT < 33 ? m414Cixm(this.f361Cixm) : null;
        if (!z2 && localeListCompatM414Cixm != null) {
            localeListCompatM414Cixm = m420oBRSAaYb(this.f361Cixm.getResources().getConfiguration());
        }
        boolean zM407sNJMlCixm = m407sNJMlCixm(iM412bLdHgwGPDjtfZs, localeListCompatM414Cixm, z);
        if (iM385x6428a58a == 0) {
            m371AaYbLdH(this.f361Cixm).m454oBRSAaY();
        } else {
            AutoNightModeManager autoNightModeManager = this.f380oBRSAaYbLdHgwGPD;
            if (autoNightModeManager != null) {
                autoNightModeManager.m453zyhKqkFVOX();
            }
        }
        if (iM385x6428a58a == 3) {
            m365x30d4d93a(this.f361Cixm).m454oBRSAaY();
            return zM407sNJMlCixm;
        }
        AutoNightModeManager autoNightModeManager2 = this.f334yhKqkFVOXoB;
        if (autoNightModeManager2 != null) {
            autoNightModeManager2.m453zyhKqkFVOX();
        }
        return zM407sNJMlCixm;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public LocaleListCompat m414Cixm(Context context) {
        LocaleListCompat localeListCompatM321zyhKqkFVOX;
        LocaleListCompat localeListCompatM4553oBRSAaY;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 || (localeListCompatM321zyhKqkFVOX = AppCompatDelegate.m321zyhKqkFVOX()) == null) {
            return null;
        }
        LocaleListCompat localeListCompatM420oBRSAaYb = m420oBRSAaYb(context.getApplicationContext().getResources().getConfiguration());
        if (i >= 24) {
            localeListCompatM4553oBRSAaY = LocaleOverlayHelper.m501EcrQTnpuWeUzy(localeListCompatM321zyhKqkFVOX, localeListCompatM420oBRSAaYb);
        } else {
            localeListCompatM4553oBRSAaY = localeListCompatM321zyhKqkFVOX.m4557jtfZsNJMlC() ? LocaleListCompat.m4553oBRSAaY() : LocaleListCompat.m4551ixm(Api21Impl.m436EcrQTnpuWeUzy(localeListCompatM321zyhKqkFVOX.m4554RSAaYb(0)));
        }
        return localeListCompatM4553oBRSAaY.m4557jtfZsNJMlC() ? localeListCompatM420oBRSAaYb : localeListCompatM4553oBRSAaY;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m415Cixm(MenuBuilder menuBuilder) {
        if (this.f373JMlC) {
            return;
        }
        this.f373JMlC = true;
        this.f376VOXoBRSAaYb.mo894lCixm();
        Window.Callback callbackM363fZsNJMlCixm = m363fZsNJMlCixm();
        if (callbackM363fZsNJMlCixm != null && !this.f381oBRSAaYb) {
            callbackM363fZsNJMlCixm.onPanelClosed(108, menuBuilder);
        }
        this.f373JMlC = false;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public void m416tfZsNJMlCixm(int i) {
        m393YbLdHgwG(m391xm(i, true), true);
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final void m417fZsNJMl(boolean z) {
        DecorContentParent decorContentParent = this.f376VOXoBRSAaYb;
        if (decorContentParent == null || !decorContentParent.mo891RSAaYb() || (ViewConfiguration.get(this.f361Cixm).hasPermanentMenuKey() && !this.f376VOXoBRSAaYb.mo916oBRSAaY())) {
            PanelFeatureState panelFeatureStateM391xm = m391xm(0, true);
            panelFeatureStateM391xm.f426zyhKqkFVOX = true;
            m393YbLdHgwG(panelFeatureStateM391xm, false);
            m374JMlC(panelFeatureStateM391xm, null);
            return;
        }
        Window.Callback callbackM363fZsNJMlCixm = m363fZsNJMlCixm();
        if (this.f376VOXoBRSAaYb.mo889EcrQTnpuWeUzy() && z) {
            this.f376VOXoBRSAaYb.mo911jtfZsNJMlC();
            if (this.f381oBRSAaYb) {
                return;
            }
            callbackM363fZsNJMlCixm.onPanelClosed(108, m391xm(0, true).f412fZsNJMl);
            return;
        }
        if (callbackM363fZsNJMlCixm == null || this.f381oBRSAaYb) {
            return;
        }
        if (this.f374Cixm && (this.f332yhKqkFVOX & 1) != 0) {
            this.f350XoBRSAaYbLdHgw.getDecorView().removeCallbacks(this.f375bLdHgwGPDjtfZs);
            this.f375bLdHgwGPDjtfZs.run();
        }
        PanelFeatureState panelFeatureStateM391xm2 = m391xm(0, true);
        MenuBuilder menuBuilder = panelFeatureStateM391xm2.f412fZsNJMl;
        if (menuBuilder == null || panelFeatureStateM391xm2.f425OXoBRSAaYbL || !callbackM363fZsNJMlCixm.onPreparePanel(0, panelFeatureStateM391xm2.f414lCixm, menuBuilder)) {
            return;
        }
        callbackM363fZsNJMlCixm.onMenuOpened(108, panelFeatureStateM391xm2.f412fZsNJMl);
        this.f376VOXoBRSAaYb.mo913qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final int m418OXoBRSAaYbLdHg(WindowInsetsCompat windowInsetsCompat, Rect rect) {
        int iM5227DjtfZs;
        boolean z;
        boolean z2;
        if (windowInsetsCompat != null) {
            iM5227DjtfZs = windowInsetsCompat.m5227DjtfZs();
        } else {
            iM5227DjtfZs = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f377Cixm;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f377Cixm.getLayoutParams();
            boolean z3 = true;
            if (this.f377Cixm.isShown()) {
                if (this.f372HgwGPDjtfZsNJMl == null) {
                    this.f372HgwGPDjtfZsNJMl = new Rect();
                    this.f371Cixm = new Rect();
                }
                Rect rect2 = this.f372HgwGPDjtfZsNJMl;
                Rect rect3 = this.f371Cixm;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.m5229fZsNJMl(), windowInsetsCompat.m5227DjtfZs(), windowInsetsCompat.m5240YbLdHgwGPDjtfZsN(), windowInsetsCompat.m5231lCixm());
                }
                ViewUtils.m1632zyhKqkFVOX(this.f363YbLdHgwG, rect2, rect3);
                int i = rect2.top;
                int i2 = rect2.left;
                int i3 = rect2.right;
                WindowInsetsCompat windowInsetsCompatM4954zyhKqkFVO = ViewCompat.m4954zyhKqkFVO(this.f363YbLdHgwG);
                int iM5229fZsNJMl = windowInsetsCompatM4954zyhKqkFVO == null ? 0 : windowInsetsCompatM4954zyhKqkFVO.m5229fZsNJMl();
                int iM5240YbLdHgwGPDjtfZsN = windowInsetsCompatM4954zyhKqkFVO == null ? 0 : windowInsetsCompatM4954zyhKqkFVO.m5240YbLdHgwGPDjtfZsN();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || this.f338 != null) {
                    View view = this.f338;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iM5229fZsNJMl || marginLayoutParams2.rightMargin != iM5240YbLdHgwGPDjtfZsN) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iM5229fZsNJMl;
                            marginLayoutParams2.rightMargin = iM5240YbLdHgwGPDjtfZsN;
                            this.f338.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f361Cixm);
                    this.f338 = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM5229fZsNJMl;
                    layoutParams.rightMargin = iM5240YbLdHgwGPDjtfZsN;
                    this.f363YbLdHgwG.addView(this.f338, -1, layoutParams);
                }
                View view3 = this.f338;
                z3 = view3 != null;
                if (z3 && view3.getVisibility() != 0) {
                    m362lCixm(this.f338);
                }
                if (!this.f342Cixm && z3) {
                    iM5227DjtfZs = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.f377Cixm.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f338;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return iM5227DjtfZs;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final boolean m419oBRSAaYbLdHgwGPD(PanelFeatureState panelFeatureState) {
        panelFeatureState.m458RSAaYb(m361hKqkFVOXoB());
        panelFeatureState.f424qkFVOXoBRSAaY = new ListMenuDecorView(panelFeatureState.f410DjtfZs);
        panelFeatureState.f418ixm = 81;
        return true;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public LocaleListCompat m420oBRSAaYb(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? Api24Impl.m438EcrQTnpuWeUzy(configuration) : LocaleListCompat.m4551ixm(Api21Impl.m436EcrQTnpuWeUzy(configuration.locale));
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public void m422x9b5a29ab(int i) {
        if (i == 108) {
            ActionBar actionBarMo345OXoBRSAaYbL = mo345OXoBRSAaYbL();
            if (actionBarMo345OXoBRSAaYbL != null) {
                actionBarMo345OXoBRSAaYbL.mo227puWeUzyhK(false);
                return;
            }
            return;
        }
        if (i == 0) {
            PanelFeatureState panelFeatureStateM391xm = m391xm(i, true);
            if (panelFeatureStateM391xm.f416RSAaYbLdHgwGP) {
                m393YbLdHgwG(panelFeatureStateM391xm, false);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo347hKqkFVOX(Bundle bundle) {
        m358RSAaYbLdHg();
    }

    public AppCompatDelegateImpl(Dialog dialog, AppCompatCallback appCompatCallback) {
        this(dialog.getContext(), dialog.getWindow(), appCompatCallback, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final ViewGroup m364() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f361Cixm.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme);
        int i = androidx.appcompat.R.styleable.AppCompatTheme_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException(xcsxTCsNzokgj.veWPJd);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_windowNoTitle, false)) {
            mo324lCixm(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i, false)) {
            mo324lCixm(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            mo324lCixm(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            mo324lCixm(10);
        }
        this.f333RSAaYbLdHg = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        m379kFVOXoBRSAaY();
        this.f350XoBRSAaYbLdHgw.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f361Cixm);
        if (this.f351kFVOXoBRSAaY) {
            viewGroup = this.f342Cixm ? (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f333RSAaYbLdHg) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f367zyhK = false;
            this.f353SAaYbLdH = false;
        } else if (this.f353SAaYbLdH) {
            TypedValue typedValue = new TypedValue();
            this.f361Cixm.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ContextThemeWrapper(this.f361Cixm, typedValue.resourceId) : this.f361Cixm).inflate(androidx.appcompat.R.layout.abc_screen_toolbar, (ViewGroup) null);
            DecorContentParent decorContentParent = (DecorContentParent) viewGroup.findViewById(androidx.appcompat.R.id.decor_content_parent);
            this.f376VOXoBRSAaYb = decorContentParent;
            decorContentParent.setWindowCallback(m363fZsNJMlCixm());
            if (this.f367zyhK) {
                this.f376VOXoBRSAaYb.mo905puWeUzyhK(109);
            }
            if (this.f358Cixm) {
                this.f376VOXoBRSAaYb.mo905puWeUzyhK(2);
            }
            if (this.f369MlCixm) {
                this.f376VOXoBRSAaYb.mo905puWeUzyhK(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f353SAaYbLdH + ", windowActionBarOverlay: " + this.f367zyhK + ", android:windowIsFloating: " + this.f333RSAaYbLdHg + ", windowActionModeOverlay: " + this.f342Cixm + ", windowNoTitle: " + this.f351kFVOXoBRSAaY + " }");
        }
        ViewCompat.m4976qkFVOXoB(viewGroup, new OnApplyWindowInsetsListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public WindowInsetsCompat mo424zyhKqkFVOX(View view, WindowInsetsCompat windowInsetsCompat) {
                int iM5227DjtfZs = windowInsetsCompat.m5227DjtfZs();
                int iM418OXoBRSAaYbLdHg = AppCompatDelegateImpl.this.m418OXoBRSAaYbLdHg(windowInsetsCompat, null);
                if (iM5227DjtfZs != iM418OXoBRSAaYbLdHg) {
                    windowInsetsCompat = windowInsetsCompat.m5230EcrQTnpuWeU(windowInsetsCompat.m5229fZsNJMl(), iM418OXoBRSAaYbLdHg, windowInsetsCompat.m5240YbLdHgwGPDjtfZsN(), windowInsetsCompat.m5231lCixm());
                }
                return ViewCompat.m4962x6428a58a(view, windowInsetsCompat);
            }
        });
        if (this.f376VOXoBRSAaYb == null) {
            this.f331vIEcrQTnpuWeU = (TextView) viewGroup.findViewById(androidx.appcompat.R.id.title);
        }
        ViewUtils.m1631ixm(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(androidx.appcompat.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f350XoBRSAaYbLdHgw.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f350XoBRSAaYbLdHgw.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ContentFrameLayout.OnAttachListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.5
            @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
            public void onDetachedFromWindow() {
                AppCompatDelegateImpl.this.m402MlCixm();
            }

            @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public void mo426zyhKqkFVOX() {
            }
        });
        return viewGroup;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public int m412bLdHgwGPDjtfZs(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService(SpZuYIVeht.gAtEOue)).getNightMode() == 0) {
                    return -1;
                }
                return m371AaYbLdH(context).mo452ixm();
            }
            if (i != 1 && i != 2) {
                if (i == 3) {
                    return m365x30d4d93a(context).mo452ixm();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final int m421jtfZsNJMl(Context context) {
        int i;
        if (!this.f359HgwGPDjtf && (this.f346EcrQTnpuWeU instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    i = 269221888;
                } else {
                    i = i2 >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f346EcrQTnpuWeU.getClass()), i);
                if (activityInfo != null) {
                    this.f368sNJMlC = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.d(QoFXof.vlQUmTPNxyvz, "Exception while getting ActivityInfo", e);
                this.f368sNJMlC = 0;
            }
        }
        this.f359HgwGPDjtf = true;
        return this.f368sNJMlC;
    }

    public AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback, Object obj) {
        AppCompatActivity appCompatActivityM360sNJMl;
        this.f378Cixm = null;
        this.f348LdHgwGPDjtfZ = true;
        this.f364qkFVOXoB = -100;
        this.f375bLdHgwGPDjtfZs = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.2
            @Override // java.lang.Runnable
            public void run() {
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                if ((appCompatDelegateImpl.f332yhKqkFVOX & 1) != 0) {
                    appCompatDelegateImpl.m397zyhK(0);
                }
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                if ((appCompatDelegateImpl2.f332yhKqkFVOX & Buffer.SEGMENTING_THRESHOLD) != 0) {
                    appCompatDelegateImpl2.m397zyhK(108);
                }
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f374Cixm = false;
                appCompatDelegateImpl3.f332yhKqkFVOX = 0;
            }
        };
        this.f361Cixm = context;
        this.f356OXoBRSAa = appCompatCallback;
        this.f346EcrQTnpuWeU = obj;
        if (this.f364qkFVOXoB == -100 && (obj instanceof Dialog) && (appCompatActivityM360sNJMl = m360sNJMl()) != null) {
            this.f364qkFVOXoB = appCompatActivityM360sNJMl.m308tfZsNJMlCixm().mo340zyhKq();
        }
        if (this.f364qkFVOXoB == -100) {
            SimpleArrayMap simpleArrayMap = f330x9b5a29ab;
            Integer num = (Integer) simpleArrayMap.get(obj.getClass().getName());
            if (num != null) {
                this.f364qkFVOXoB = num.intValue();
                simpleArrayMap.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            m386YbLdHgwGPDjtfZsN(window);
        }
        AppCompatDrawableManager.m1033puWeUzyhK();
    }
}
