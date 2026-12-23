package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.arch.core.util.Function;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.SharedElementCallback;
import androidx.core.view.LayoutInflaterCompat;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.loader.app.LoaderManager;
import androidx.p000activity.result.ActivityResultCallback;
import androidx.p000activity.result.ActivityResultCaller;
import androidx.p000activity.result.ActivityResultLauncher;
import androidx.p000activity.result.ActivityResultRegistry;
import androidx.p000activity.result.ActivityResultRegistryOwner;
import androidx.p000activity.result.contract.ActivityResultContract;
import androidx.p002lifecycle.C0149ViewTreeViewModelStoreOwner;
import androidx.p002lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleEventObserver;
import androidx.p002lifecycle.LifecycleOwner;
import androidx.p002lifecycle.LifecycleRegistry;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.MutableLiveData;
import androidx.p002lifecycle.SavedStateHandleSupport;
import androidx.p002lifecycle.ViewModelProvider;
import androidx.p002lifecycle.ViewModelStore;
import androidx.p002lifecycle.ViewModelStoreOwner;
import androidx.p002lifecycle.viewmodel.CreationExtras;
import androidx.p002lifecycle.viewmodel.MutableCreationExtras;
import androidx.p003savedstate.SavedStateRegistry;
import androidx.p003savedstate.SavedStateRegistryController;
import androidx.p003savedstate.SavedStateRegistryOwner;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ActivityResultCaller {

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public static final Object f6402bLdHgwGPDjtfZs = new Object();

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f6403vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f6405RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f6407hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Fragment f6409lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean f6411;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean f6412x30d4d93a;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f6413xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public View f6414Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f6415OXoBRS;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public String f6416AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public FragmentManager f6417zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f6418EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public SparseArray f6419VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public String f6420LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Bundle f6421RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f6422XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Bundle f6423zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f6425eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean f6426SAaYbLdH;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public Fragment f6428x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f6429OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public FragmentHostCallback f6430YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f6431Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public SavedStateRegistryController f6432HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f6433sNJMlCixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public LifecycleRegistry f6435xm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Bundle f6436EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f6437YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public FragmentViewLifecycleOwner f6438qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f6439YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public ViewGroup f6440zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public ViewModelProvider.Factory f6441sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Boolean f6442LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f6444ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public AnimationInfo f6445JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f6447VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f6450Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean f6451tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public int f6452oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public LayoutInflater f6454jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f6455hKqkFVOX = -1;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public String f6449jtfZsNJMlC = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public String f6427ZsNJMlCixm = null;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public Boolean f6434Cixm = null;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public FragmentManager f6448Cixm = new FragmentManagerImpl();

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean f6443MlCixm = true;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean f6424kFVOXoBRSAaY = true;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public Runnable f6410EcrQTnpuW = new Runnable() { // from class: androidx.fragment.app.Fragment.1
        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.m6492npuWeUzy();
        }
    };

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public Lifecycle.State f6453oBRSAaYb = Lifecycle.State.RESUMED;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public MutableLiveData f6408fZsNJMlCixm = new MutableLiveData();

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final AtomicInteger f6406yhKqkFVOXoB = new AtomicInteger();

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final ArrayList f6446Cixm = new ArrayList();

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final OnPreAttachedListener f6404yhKqkFVOX = new OnPreAttachedListener() { // from class: androidx.fragment.app.Fragment.2
        @Override // androidx.fragment.app.Fragment.OnPreAttachedListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo6604zyhKqkFVOX() {
            Fragment.this.f6432HgwGPDjtf.m14918ixm();
            SavedStateHandleSupport.m7187ixm(Fragment.this);
        }
    };

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$10, reason: invalid class name */
    class AnonymousClass10 extends ActivityResultLauncher<Object> {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ AtomicReference f6457zyhKqkFVOX;

        @Override // androidx.p000activity.result.ActivityResultLauncher
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo126EcrQTnpuWeUzy(Object obj, ActivityOptionsCompat activityOptionsCompat) {
            ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) this.f6457zyhKqkFVOX.get();
            if (activityResultLauncher == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            activityResultLauncher.mo126EcrQTnpuWeUzy(obj, activityOptionsCompat);
        }

        @Override // androidx.p000activity.result.ActivityResultLauncher
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo127ixm() {
            ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) this.f6457zyhKqkFVOX.getAndSet(null);
            if (activityResultLauncher != null) {
                activityResultLauncher.mo127ixm();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$7, reason: invalid class name */
    class AnonymousClass7 implements Function<Void, ActivityResultRegistry> {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ Fragment f6464zyhKqkFVOX;

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ActivityResultRegistry apply(Void r3) {
            Fragment fragment = this.f6464zyhKqkFVOX;
            Object obj = fragment.f6430YbLdHgwGPDjtfZsN;
            return obj instanceof ActivityResultRegistryOwner ? ((ActivityResultRegistryOwner) obj).mo25qkFVOXoB() : fragment.m6566vIEcr().mo25qkFVOXoB();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$8, reason: invalid class name */
    class AnonymousClass8 implements Function<Void, ActivityResultRegistry> {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ActivityResultRegistry f6465zyhKqkFVOX;

        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ActivityResultRegistry apply(Void r1) {
            return this.f6465zyhKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$9, reason: invalid class name */
    class AnonymousClass9 extends OnPreAttachedListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ AtomicReference f6466EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final /* synthetic */ ActivityResultCallback f6467RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final /* synthetic */ ActivityResultContract f6468ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ Function f6469zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ Fragment f6470oBRSAaY;

        @Override // androidx.fragment.app.Fragment.OnPreAttachedListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo6604zyhKqkFVOX() {
            String strM6477DjtfZs = this.f6470oBRSAaY.m6477DjtfZs();
            this.f6466EcrQTnpuWeUzy.set(((ActivityResultRegistry) this.f6469zyhKqkFVOX.apply(null)).m132fZsNJMl(strM6477DjtfZs, this.f6470oBRSAaY, this.f6468ixm, this.f6467RSAaYb));
        }
    }

    public static class AnimationInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f6471EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Object f6472DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f6473RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Object f6474fZsNJMl = null;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public Boolean f6475EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public ArrayList f6476lCixm;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public View f6477lCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public SharedElementCallback f6478DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public Object f6479RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Object f6480qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public float f6481ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f6482ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public ArrayList f6483puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public View f6484zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Object f6485YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Object f6486zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f6487jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public boolean f6488xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f6489qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public SharedElementCallback f6490OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public Boolean f6491zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f6492oBRSAaY;

        public AnimationInfo() {
            Object obj = Fragment.f6402bLdHgwGPDjtfZs;
            this.f6485YbLdHgwGPDjtfZsN = obj;
            this.f6472DjtfZs = null;
            this.f6480qkFVOXoB = obj;
            this.f6486zyhKq = null;
            this.f6479RSAaYbLdHgwGP = obj;
            this.f6490OXoBRSAaYbL = null;
            this.f6478DjtfZsNJMl = null;
            this.f6481ixm = 1.0f;
            this.f6477lCixm = null;
        }
    }

    public static class Api19Impl {
        private Api19Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m6607zyhKqkFVOX(View view) {
            view.cancelPendingInputEvents();
        }
    }

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static abstract class OnPreAttachedListener {
        private OnPreAttachedListener() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public abstract void mo6604zyhKqkFVOX();
    }

    public Fragment() {
        m6562MlCixm();
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static Fragment m6472zyhK(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) FragmentFactory.m6651RSAaYb(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.m6489x6321fc81(bundle);
            return fragment;
        } catch (IllegalAccessException e) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (java.lang.InstantiationException e2) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e4);
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f6426SAaYbLdH = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m6566vIEcr().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f6426SAaYbLdH = true;
    }

    public void startActivityForResult(Intent intent, int i) {
        m6557xd142c30e(intent, i, null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f6449jtfZsNJMlC);
        if (this.f6444ixm != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f6444ixm));
        }
        if (this.f6420LdHgwGPDjtfZ != null) {
            sb.append(" tag=");
            sb.append(this.f6420LdHgwGPDjtfZ);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public void mo6447GPDjtfZsNJMl() {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean m6473vIEcrQTnpuWeU() {
        return this.f6424kFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N, reason: contains not printable characters */
    public void m6474GPDjtfZsN(boolean z) {
        FragmentStrictMode.m7008zyhKq(this, z);
        if (!this.f6424kFVOXoBRSAaY && z && this.f6455hKqkFVOX < 5 && this.f6417zyhKq != null && m6493Cixm() && this.f6412x30d4d93a) {
            FragmentManager fragmentManager = this.f6417zyhKq;
            fragmentManager.m6781sNJMlCixm(fragmentManager.m6804hKqkFVOX(this));
        }
        this.f6424kFVOXoBRSAaY = z;
        this.f6405RSAaYbLdHg = this.f6455hKqkFVOX < 5 && !z;
        if (this.f6436EcrQTnpuWeUz != null) {
            this.f6442LdHgwGPDjtfZsNJM = Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public void mo6448yhKqkFVOX(Bundle bundle) {
        this.f6426SAaYbLdH = true;
        m6596qkFVOXoBRS(bundle);
        if (this.f6448Cixm.m6757qkFVOXoBRSAaY(1)) {
            return;
        }
        this.f6448Cixm.m6724zyhKqkFVO();
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final boolean m6475RSAaYbLdHg() {
        return this.f6437YbLdHgwG;
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public void m6476yhKqkFVOXoB(Fragment fragment) {
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String m6477DjtfZs() {
        return "fragment_" + this.f6449jtfZsNJMlC + "_rq#" + this.f6406yhKqkFVOXoB.getAndIncrement();
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public void mo6478sNJMl(View view, Bundle bundle) {
    }

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public void m6479RSAaYbLdHg(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public void m6480GPDjtfZsNJ() {
        boolean zM6737XoBRSAaYbLdH = this.f6417zyhKq.m6737XoBRSAaYbLdH(this);
        Boolean bool = this.f6434Cixm;
        if (bool == null || bool.booleanValue() != zM6737XoBRSAaYbLdH) {
            this.f6434Cixm = Boolean.valueOf(zM6737XoBRSAaYbLdH);
            m6554npuWeUzy(zM6737XoBRSAaYbLdH);
            this.f6448Cixm.m6745YbLdHgwGPDjtfZsN();
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean m6481hKqkFVOXoB() {
        if (!this.f6443MlCixm) {
            return false;
        }
        FragmentManager fragmentManager = this.f6417zyhKq;
        return fragmentManager == null || fragmentManager.m6766npuWeUzy(this.f6428x6428a58a);
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public void m6482lCixm(Bundle bundle) {
        this.f6448Cixm.m6694sNJMl();
        this.f6455hKqkFVOX = 1;
        this.f6426SAaYbLdH = false;
        this.f6435xm.mo7081zyhKqkFVOX(new LifecycleEventObserver() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.p002lifecycle.LifecycleEventObserver
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                View view;
                if (event != Lifecycle.Event.ON_STOP || (view = Fragment.this.f6414Cixm) == null) {
                    return;
                }
                Api19Impl.m6607zyhKqkFVOX(view);
            }
        });
        this.f6432HgwGPDjtf.m14917RSAaYb(bundle);
        mo6448yhKqkFVOX(bundle);
        this.f6412x30d4d93a = true;
        if (this.f6426SAaYbLdH) {
            this.f6435xm.m7103puWeUzyhK(Lifecycle.Event.ON_CREATE);
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onCreate()");
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public void mo6450fZsNJMlCixm(Bundle bundle) {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int m6483lCixm() {
        Lifecycle.State state = this.f6453oBRSAaYb;
        return (state == Lifecycle.State.INITIALIZED || this.f6428x6428a58a == null) ? state.ordinal() : Math.min(state.ordinal(), this.f6428x6428a58a.m6483lCixm());
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final boolean m6484EcrQTnpuW() {
        return this.f6415OXoBRS;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public View m6485() {
        return this.f6414Cixm;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final boolean m6486x30d4d93a() {
        return this.f6425eUzyhK;
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public boolean m6487lCixm(MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Fragment m6488fZsNJMl(String str) {
        return str.equals(this.f6449jtfZsNJMlC) ? this : this.f6448Cixm.m6802jtfZsNJMl(str);
    }

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public void m6489x6321fc81(Bundle bundle) {
        if (this.f6417zyhKq != null && m6598oBRSAaYb()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f6423zyhKqkFVO = bundle;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Resources m6490xb13f1487() {
        return m6505gwGPDjtfZsNJ().getResources();
    }

    @Override // androidx.p002lifecycle.ViewModelStoreOwner
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public ViewModelStore mo14EcrQTnpuWeU() {
        if (this.f6417zyhKq == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m6483lCixm() != Lifecycle.State.INITIALIZED.ordinal()) {
            return this.f6417zyhKq.m6740zyhKq(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public Animator m6491LdHgwGPDj(int i, boolean z, int i2) {
        return null;
    }

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public void m6492npuWeUzy() {
        if (this.f6445JMlC == null || !m6499lCixm().f6488xm) {
            return;
        }
        if (this.f6430YbLdHgwGPDjtfZsN == null) {
            m6499lCixm().f6488xm = false;
        } else if (Looper.myLooper() != this.f6430YbLdHgwGPDjtfZsN.m6657zyhKqkFVOX().getLooper()) {
            this.f6430YbLdHgwGPDjtfZsN.m6657zyhKqkFVOX().postAtFrontOfQueue(new Runnable() { // from class: androidx.fragment.app.Fragment.3
                @Override // java.lang.Runnable
                public void run() {
                    Fragment.this.m6570jtfZsNJMlC(false);
                }
            });
        } else {
            m6570jtfZsNJMlC(true);
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final boolean m6493Cixm() {
        return this.f6430YbLdHgwGPDjtfZsN != null && this.f6422XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public void m6494xb6ca75cb() {
        this.f6455hKqkFVOX = -1;
        this.f6426SAaYbLdH = false;
        mo6462EcrQTnpuWeUzyhK();
        this.f6454jtfZsNJMl = null;
        if (this.f6426SAaYbLdH) {
            if (this.f6448Cixm.m6703lCixm()) {
                return;
            }
            this.f6448Cixm.m6735ZsNJMlCixm();
            this.f6448Cixm = new FragmentManagerImpl();
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDetach()");
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public void m6495xa7fb02d5(boolean z) {
        m6498kFVOXoB(z);
    }

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    public final void m6496EcrQTnpuWeUzy(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f6419VOXoBRSAa;
        if (sparseArray != null) {
            this.f6414Cixm.restoreHierarchyState(sparseArray);
            this.f6419VOXoBRSAa = null;
        }
        if (this.f6414Cixm != null) {
            this.f6438qkFVOXoB.m6959jtfZsNJMlC(this.f6421RSAaY);
            this.f6421RSAaY = null;
        }
        this.f6426SAaYbLdH = false;
        mo6454NJMlC(bundle);
        if (this.f6426SAaYbLdH) {
            if (this.f6414Cixm != null) {
                this.f6438qkFVOXoB.m6956EcrQTnpuWeUzy(Lifecycle.Event.ON_CREATE);
            }
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public Object m6497OXoBRS() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        Object obj = animationInfo.f6480qkFVOXoB;
        return obj == f6402bLdHgwGPDjtfZs ? m6546EcrQTnpuWeUz() : obj;
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public void m6498kFVOXoB(boolean z) {
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AnimationInfo m6499lCixm() {
        if (this.f6445JMlC == null) {
            this.f6445JMlC = new AnimationInfo();
        }
        return this.f6445JMlC;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m6500AaYbLdH() {
        return this.f6455hKqkFVOX >= 7;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public Object m6501zyhKq() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f6486zyhKq;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Fragment m6502EcrQTnpuWeU() {
        return this.f6428x6428a58a;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public SharedElementCallback m6503VOXoBRSAa() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f6478DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public void m6504fZsNJMlCix() {
    }

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public final Context m6505gwGPDjtfZsNJ() {
        Context contextM6518lCixm = m6518lCixm();
        if (contextM6518lCixm != null) {
            return contextM6518lCixm;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public void m6506JMlC(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final Fragment m6507LdHgwGPDjtfZ() {
        return m6590tfZsNJMlCixm(true);
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public void mo6508puWeUzyh() {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public View m6509RSAaY() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f6477lCixm;
    }

    /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡, reason: contains not printable characters */
    public void m6510xm(ArrayList arrayList, ArrayList arrayList2) {
        m6499lCixm();
        AnimationInfo animationInfo = this.f6445JMlC;
        animationInfo.f6483puWeUzyhK = arrayList;
        animationInfo.f6476lCixm = arrayList2;
    }

    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
    public void m6511YbLdHgwGPDjtf(boolean z) {
        if (this.f6445JMlC == null) {
            return;
        }
        m6499lCixm().f6471EcrQTnpuWeUzy = z;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean m6512XoBRSAaYbLdHgw() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return false;
        }
        return animationInfo.f6471EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public LayoutInflater m6513zyhKqkFVO(Bundle bundle) {
        FragmentHostCallback fragmentHostCallback = this.f6430YbLdHgwGPDjtfZsN;
        if (fragmentHostCallback == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterMo6628hKqkFVOX = fragmentHostCallback.mo6628hKqkFVOX();
        LayoutInflaterCompat.m4842zyhKqkFVOX(layoutInflaterMo6628hKqkFVOX, this.f6448Cixm.m6780HgwGPDjtfZsNJMl());
        return layoutInflaterMo6628hKqkFVOX;
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C */
    public void mo6454NJMlC(Bundle bundle) {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public void m6514tfZsNJ(boolean z) {
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final boolean m6515kFVOXoBRSAaY() {
        if (this.f6451tfZsNJMlCixm) {
            return true;
        }
        FragmentManager fragmentManager = this.f6417zyhKq;
        return fragmentManager != null && fragmentManager.m6733TnpuWeUzyhK(this.f6428x6428a58a);
    }

    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ, reason: contains not printable characters */
    public void m6516zyhKqkFVO(Intent intent, Bundle bundle) {
        FragmentHostCallback fragmentHostCallback = this.f6430YbLdHgwGPDjtfZsN;
        if (fragmentHostCallback != null) {
            fragmentHostCallback.m6655EcrQTnpuWeUz(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public void m6517vIEcrQTnpuWeUz() {
        this.f6448Cixm.m6735ZsNJMlCixm();
        this.f6435xm.m7103puWeUzyhK(Lifecycle.Event.ON_DESTROY);
        this.f6455hKqkFVOX = 0;
        this.f6426SAaYbLdH = false;
        this.f6412x30d4d93a = false;
        mo6508puWeUzyh();
        if (this.f6426SAaYbLdH) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroy()");
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public Context m6518lCixm() {
        FragmentHostCallback fragmentHostCallback = this.f6430YbLdHgwGPDjtfZsN;
        if (fragmentHostCallback == null) {
            return null;
        }
        return fragmentHostCallback.m6654RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int m6519eUzyhK() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f6492oBRSAaY;
    }

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public void m6520Cixm(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public void m6521SAaYbLdH() {
        m6562MlCixm();
        this.f6416AaYbLdH = this.f6449jtfZsNJMlC;
        this.f6449jtfZsNJMlC = UUID.randomUUID().toString();
        this.f6422XoBRSAaYbLdHgw = false;
        this.f6425eUzyhK = false;
        this.f6439YbLdHgw = false;
        this.f6415OXoBRS = false;
        this.f6413xb13f1487 = false;
        this.f6433sNJMlCixm = 0;
        this.f6417zyhKq = null;
        this.f6448Cixm = new FragmentManagerImpl();
        this.f6430YbLdHgwGPDjtfZsN = null;
        this.f6444ixm = 0;
        this.f6450Cixm = 0;
        this.f6420LdHgwGPDjtfZ = null;
        this.f6451tfZsNJMlCixm = false;
        this.f6437YbLdHgwG = false;
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public void m6522npuWeUzy() {
        onLowMemory();
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public void m6523TnpuWeUzyhK(Menu menu) {
    }

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public void m6524Cixm(int i, int i2, int i3, int i4) {
        if (this.f6445JMlC == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        m6499lCixm().f6482ixm = i;
        m6499lCixm().f6473RSAaYb = i2;
        m6499lCixm().f6492oBRSAaY = i3;
        m6499lCixm().f6487jtfZsNJMlC = i4;
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public boolean m6525fZsNJMlCixm(Menu menu) {
        boolean z = false;
        if (this.f6451tfZsNJMlCixm) {
            return false;
        }
        if (this.f6431Cixm && this.f6443MlCixm) {
            m6523TnpuWeUzyhK(menu);
            z = true;
        }
        return this.f6448Cixm.m6714zyhKq(menu) | z;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int m6526ZsNJMlCixm() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f6489qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public void mo6456hKqkFVO() {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public void m6527XoBRSAaYbLdH(int i, String[] strArr, int[] iArr) {
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public boolean m6528xad4fce11(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.f6451tfZsNJMlCixm) {
            return false;
        }
        if (this.f6431Cixm && this.f6443MlCixm) {
            m6568HgwGPDjtfZsNJMl(menu, menuInflater);
            z = true;
        }
        return this.f6448Cixm.m6700lCixm(menu, menuInflater) | z;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Object m6529sNJMlCixm() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f6474fZsNJMl;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public void m6530zyhKq(boolean z) {
    }

    @Override // androidx.p003savedstate.SavedStateRegistryOwner
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final SavedStateRegistry mo23DjtfZsNJMl() {
        return this.f6432HgwGPDjtf.getSavedStateRegistry();
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public ArrayList m6531x6428a58a() {
        ArrayList arrayList;
        AnimationInfo animationInfo = this.f6445JMlC;
        return (animationInfo == null || (arrayList = animationInfo.f6476lCixm) == null) ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J */
    public void mo6457xb182ba07(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f6448Cixm.m6694sNJMl();
        this.f6447VOXoBRSAaYb = true;
        this.f6438qkFVOXoB = new FragmentViewLifecycleOwner(this, mo14EcrQTnpuWeU());
        View viewMo6565Cixm = mo6565Cixm(layoutInflater, viewGroup, bundle);
        this.f6414Cixm = viewMo6565Cixm;
        if (viewMo6565Cixm == null) {
            if (this.f6438qkFVOXoB.m6961oBRSAaY()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f6438qkFVOXoB = null;
        } else {
            this.f6438qkFVOXoB.m6957RSAaYb();
            androidx.p002lifecycle.View.m7230zyhKqkFVOX(this.f6414Cixm, this.f6438qkFVOXoB);
            C0149ViewTreeViewModelStoreOwner.m7233zyhKqkFVOX(this.f6414Cixm, this.f6438qkFVOXoB);
            androidx.p003savedstate.View.m14921zyhKqkFVOX(this.f6414Cixm, this.f6438qkFVOXoB);
            this.f6408fZsNJMlCixm.mo7124RSAaYbLdHgwGP(this.f6438qkFVOXoB);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int m6532OXoBRSAa() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f6487jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public Object m6533YbLdHgwGPDjtfZsN() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        Object obj = animationInfo.f6479RSAaYbLdHgwGP;
        return obj == f6402bLdHgwGPDjtfZs ? m6501zyhKq() : obj;
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public void m6534sNJMlCixm() {
        this.f6448Cixm.m6795Cixm();
        if (this.f6414Cixm != null) {
            this.f6438qkFVOXoB.m6956EcrQTnpuWeUzy(Lifecycle.Event.ON_STOP);
        }
        this.f6435xm.m7103puWeUzyhK(Lifecycle.Event.ON_STOP);
        this.f6455hKqkFVOX = 4;
        this.f6426SAaYbLdH = false;
        mo6447GPDjtfZsNJMl();
        if (this.f6426SAaYbLdH) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStop()");
    }

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public void m6535EcrQTnpuWeU(int i) {
        if (this.f6445JMlC == null && i == 0) {
            return;
        }
        m6499lCixm();
        this.f6445JMlC.f6489qkFVOXoBRSAaY = i;
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public void mo6459RSAaYbLdHgwGPDjt(Bundle bundle) {
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m6536RSAaYbLdHgwGP() {
        Boolean bool;
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null || (bool = animationInfo.f6475EcrQTnpuWeU) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public LiveData m6537Cixm() {
        return this.f6408fZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final FragmentActivity m6538qkFVOXoB() {
        FragmentHostCallback fragmentHostCallback = this.f6430YbLdHgwGPDjtfZsN;
        if (fragmentHostCallback == null) {
            return null;
        }
        return (FragmentActivity) fragmentHostCallback.m6656YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public void m6539HgwGPDjtf(Activity activity) {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public Object m6540sNJMlCixm() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        Object obj = animationInfo.f6485YbLdHgwGPDjtfZsN;
        return obj == f6402bLdHgwGPDjtfZs ? m6529sNJMlCixm() : obj;
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public void m6541MlCixm() {
        mo6478sNJMl(this.f6414Cixm, this.f6436EcrQTnpuWeUz);
        this.f6448Cixm.m6720LdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final FragmentManager m6542Cixm() {
        FragmentManager fragmentManager = this.f6417zyhKq;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final boolean m6543xm() {
        View view;
        return (!m6493Cixm() || m6515kFVOXoBRSAaY() || (view = this.f6414Cixm) == null || view.getWindowToken() == null || this.f6414Cixm.getVisibility() != 0) ? false : true;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final FragmentManager m6544ixm() {
        if (this.f6430YbLdHgwGPDjtfZsN != null) {
            return this.f6448Cixm;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public void mo6545qkFVOXoBRSAaY() {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object m6546EcrQTnpuWeUz() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f6472DjtfZs;
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public void m6548ZsNJMlCixm(boolean z) {
        m6514tfZsNJ(z);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final int m6549YbLdHgwG() {
        FragmentStrictMode.m7007YbLdHgwGPDjtfZsN(this);
        return this.f6418EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public void m6550qkFVOXoB() {
        this.f6448Cixm.m6694sNJMl();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public float m6551YbLdHgw() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return 1.0f;
        }
        return animationInfo.f6481ixm;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK */
    public void mo6462EcrQTnpuWeUzyhK() {
        this.f6426SAaYbLdH = true;
    }

    @Override // androidx.p002lifecycle.LifecycleOwner
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Lifecycle mo30zyhKqkFVOX() {
        return this.f6435xm;
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public void m6553EcrQTnpuWeUzy() {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public void m6554npuWeUzy(boolean z) {
    }

    @Override // androidx.p002lifecycle.HasDefaultViewModelProviderFactory
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public CreationExtras mo31YbLdHgwGPDjtfZsN() {
        Application application;
        Context applicationContext = m6505gwGPDjtfZsNJ().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + m6505gwGPDjtfZsNJ().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (application != null) {
            mutableCreationExtras.m7240ixm(ViewModelProvider.AndroidViewModelFactory.f7013jtfZsNJMlC, application);
        }
        mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6964zyhKqkFVOX, this);
        mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6962EcrQTnpuWeUzy, this);
        if (m6573OXoBRSAaYbL() != null) {
            mutableCreationExtras.m7240ixm(SavedStateHandleSupport.f6963ixm, m6573OXoBRSAaYbL());
        }
        return mutableCreationExtras;
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public void m6555qkFVOXoBRSAaY(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f6426SAaYbLdH = true;
        FragmentHostCallback fragmentHostCallback = this.f6430YbLdHgwGPDjtfZsN;
        Activity activityM6656YbLdHgwGPDjtfZsN = fragmentHostCallback == null ? null : fragmentHostCallback.m6656YbLdHgwGPDjtfZsN();
        if (activityM6656YbLdHgwGPDjtfZsN != null) {
            this.f6426SAaYbLdH = false;
            m6506JMlC(activityM6656YbLdHgwGPDjtfZsN, attributeSet, bundle);
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public void mo6556sNJMlC(int i, int i2, Intent intent) {
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public void m6557xd142c30e(Intent intent, int i, Bundle bundle) {
        if (this.f6430YbLdHgwGPDjtfZsN != null) {
            m6542Cixm().m6778(this, intent, i, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Object m6558LdHgwGPDjtfZsNJM() {
        FragmentHostCallback fragmentHostCallback = this.f6430YbLdHgwGPDjtfZsN;
        if (fragmentHostCallback == null) {
            return null;
        }
        return fragmentHostCallback.mo6627AaYbLdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public void m6559bLdHgwGPD(boolean z) {
        if (this.f6431Cixm != z) {
            this.f6431Cixm = z;
            if (!m6493Cixm() || m6515kFVOXoBRSAaY()) {
                return;
            }
            this.f6430YbLdHgwGPDjtfZsN.mo6623VOXoBRSAa();
        }
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public void m6560Cixm() {
        this.f6448Cixm.m6694sNJMl();
        this.f6448Cixm.m6773MlCixm(true);
        this.f6455hKqkFVOX = 5;
        this.f6426SAaYbLdH = false;
        mo6464();
        if (!this.f6426SAaYbLdH) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStart()");
        }
        LifecycleRegistry lifecycleRegistry = this.f6435xm;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        lifecycleRegistry.m7103puWeUzyhK(event);
        if (this.f6414Cixm != null) {
            this.f6438qkFVOXoB.m6956EcrQTnpuWeUzy(event);
        }
        this.f6448Cixm.m6742x6428a58a();
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public void m6561fZsNJMlCixm(Bundle bundle) {
        mo6459RSAaYbLdHgwGPDjt(bundle);
        this.f6432HgwGPDjtf.m14919oBRSAaY(bundle);
        Bundle bundleM6786oBRSAaYbLdHgwGPDj = this.f6448Cixm.m6786oBRSAaYbLdHgwGPDj();
        if (bundleM6786oBRSAaYbLdHgwGPDj != null) {
            bundle.putParcelable("android:support:fragments", bundleM6786oBRSAaYbLdHgwGPDj);
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final void m6562MlCixm() {
        this.f6435xm = new LifecycleRegistry(this);
        this.f6432HgwGPDjtf = SavedStateRegistryController.m14915zyhKqkFVOX(this);
        this.f6441sNJMlC = null;
        if (this.f6446Cixm.contains(this.f6404yhKqkFVOX)) {
            return;
        }
        m6601ZsNJMlCi(this.f6404yhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final String m6563ixm(int i) {
        return m6490xb13f1487().getString(i);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m6564zyhKq() {
        Boolean bool;
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null || (bool = animationInfo.f6491zyhKqkFVOX) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public View mo6565Cixm(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.f6452oBRSAaYbLdHgwGPD;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public final FragmentActivity m6566vIEcr() {
        FragmentActivity fragmentActivityM6538qkFVOXoB = m6538qkFVOXoB();
        if (fragmentActivityM6538qkFVOXoB != null) {
            return fragmentActivityM6538qkFVOXoB;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ */
    public void mo6464() {
        this.f6426SAaYbLdH = true;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public SharedElementCallback m6567AaYbLdHgwGPDjtfZ() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f6490OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public void m6568HgwGPDjtfZsNJMl(Menu menu, MenuInflater menuInflater) {
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public void m6569sNJMlCixm(Bundle bundle) {
        this.f6448Cixm.m6694sNJMl();
        this.f6455hKqkFVOX = 3;
        this.f6426SAaYbLdH = false;
        mo6450fZsNJMlCixm(bundle);
        if (this.f6426SAaYbLdH) {
            m6600gwGPDjtfZ();
            this.f6448Cixm.m6716VOXoBRSAa();
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m6570jtfZsNJMlC(boolean z) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo != null) {
            animationInfo.f6488xm = false;
        }
        if (this.f6414Cixm == null || (viewGroup = this.f6440zyhK) == null || (fragmentManager = this.f6417zyhKq) == null) {
            return;
        }
        final SpecialEffectsController specialEffectsControllerM6968zyhKq = SpecialEffectsController.m6968zyhKq(viewGroup, fragmentManager);
        specialEffectsControllerM6968zyhKq.m6973EcrQTnpuWeU();
        if (z) {
            this.f6430YbLdHgwGPDjtfZsN.m6657zyhKqkFVOX().post(new Runnable() { // from class: androidx.fragment.app.Fragment.4
                @Override // java.lang.Runnable
                public void run() {
                    specialEffectsControllerM6968zyhKq.m6980qkFVOXoBRSAaY();
                }
            });
        } else {
            specialEffectsControllerM6968zyhKq.m6980qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int m6571xm() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f6482ixm;
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public void m6572sNJMlCi(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public FragmentContainer mo6465qkFVOXoBRSAaY() {
        return new FragmentContainer() { // from class: androidx.fragment.app.Fragment.5
            @Override // androidx.fragment.app.FragmentContainer
            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
            public boolean mo6470fZsNJMl() {
                return Fragment.this.f6414Cixm != null;
            }

            @Override // androidx.fragment.app.FragmentContainer
            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
            public View mo6471qkFVOXoBRSAaY(int i) {
                View view = Fragment.this.f6414Cixm;
                if (view != null) {
                    return view.findViewById(i);
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
            }
        };
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Bundle m6573OXoBRSAaYbL() {
        return this.f6423zyhKqkFVO;
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final View m6574Cixm() {
        View viewM6485 = m6485();
        if (viewM6485 != null) {
            return viewM6485;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final boolean m6575JMlC() {
        return this.f6433sNJMlCixm > 0;
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public void m6576oBRSAaYbLdHgwGPDj() {
        this.f6448Cixm.m6791VOXoBRSAaYb();
        if (this.f6414Cixm != null) {
            this.f6438qkFVOXoB.m6956EcrQTnpuWeUzy(Lifecycle.Event.ON_PAUSE);
        }
        this.f6435xm.m7103puWeUzyhK(Lifecycle.Event.ON_PAUSE);
        this.f6455hKqkFVOX = 6;
        this.f6426SAaYbLdH = false;
        m6553EcrQTnpuWeUzy();
        if (this.f6426SAaYbLdH) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onPause()");
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public boolean m6577Cixm(MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public void m6578DjtfZsNJ() {
        ArrayList arrayList = this.f6446Cixm;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((OnPreAttachedListener) obj).mo6604zyhKqkFVOX();
        }
        this.f6446Cixm.clear();
        this.f6448Cixm.m6775zyhKq(this.f6430YbLdHgwGPDjtfZsN, mo6465qkFVOXoBRSAaY(), this);
        this.f6455hKqkFVOX = 0;
        this.f6426SAaYbLdH = false;
        mo6466oBRSAaYbLdHgwGPD(this.f6430YbLdHgwGPDjtfZsN.m6654RSAaYbLdHgwGP());
        if (this.f6426SAaYbLdH) {
            this.f6417zyhKq.m6730eUzyhK(this);
            this.f6448Cixm.m6722RSAaY();
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public Animation m6579bLdHgwGPDjtfZs(int i, boolean z, int i2) {
        return null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public View m6580zyhKqkFVOX() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f6484zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean m6581VOXoBRSAaYb() {
        FragmentStrictMode.m7001fZsNJMl(this);
        return this.f6403vIEcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public LayoutInflater m6582bLdHgwGPDjt(Bundle bundle) {
        LayoutInflater layoutInflaterMo6467x9b5a29ab = mo6467x9b5a29ab(bundle);
        this.f6454jtfZsNJMl = layoutInflaterMo6467x9b5a29ab;
        return layoutInflaterMo6467x9b5a29ab;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public ArrayList m6583Cixm() {
        ArrayList arrayList;
        AnimationInfo animationInfo = this.f6445JMlC;
        return (animationInfo == null || (arrayList = animationInfo.f6483puWeUzyhK) == null) ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int m6584jtfZsNJMlC() {
        return this.f6444ixm;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final String m6585Cixm() {
        return this.f6420LdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public void m6586bLdHgwGPDj(View view) {
        m6499lCixm().f6477lCixm = view;
    }

    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ, reason: contains not printable characters */
    public void m6587xm(Intent intent) {
        m6516zyhKqkFVO(intent, null);
    }

    /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi, reason: contains not printable characters */
    public void m6588ZsNJMlCi(boolean z) {
        FragmentStrictMode.m7004qkFVOXoB(this);
        this.f6403vIEcrQTnpuWeU = z;
        FragmentManager fragmentManager = this.f6417zyhKq;
        if (fragmentManager == null) {
            this.f6411 = true;
        } else if (z) {
            fragmentManager.m6693DjtfZs(this);
        } else {
            fragmentManager.m6792bLdHgwGPDjt(this);
        }
    }

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public void m6589oBRSAaYbLdHgw(boolean z) {
        if (this.f6443MlCixm != z) {
            this.f6443MlCixm = z;
            if (this.f6431Cixm && m6493Cixm() && !m6515kFVOXoBRSAaY()) {
                this.f6430YbLdHgwGPDjtfZsN.mo6623VOXoBRSAa();
            }
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final Fragment m6590tfZsNJMlCixm(boolean z) {
        String str;
        if (z) {
            FragmentStrictMode.m7000DjtfZs(this);
        }
        Fragment fragment = this.f6409lCixm;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.f6417zyhKq;
        if (fragmentManager == null || (str = this.f6427ZsNJMlCixm) == null) {
            return null;
        }
        return fragmentManager.m6727kFVOXoBRSAaY(str);
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public void m6591hKqkFVOX() {
        this.f6448Cixm.m6694sNJMl();
        this.f6448Cixm.m6773MlCixm(true);
        this.f6455hKqkFVOX = 7;
        this.f6426SAaYbLdH = false;
        mo6545qkFVOXoBRSAaY();
        if (!this.f6426SAaYbLdH) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onResume()");
        }
        LifecycleRegistry lifecycleRegistry = this.f6435xm;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        lifecycleRegistry.m7103puWeUzyhK(event);
        if (this.f6414Cixm != null) {
            this.f6438qkFVOXoB.m6956EcrQTnpuWeUzy(event);
        }
        this.f6448Cixm.m6793Cixm();
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public boolean m6592VOXoBRSAa(MenuItem menuItem) {
        if (this.f6451tfZsNJMlCixm) {
            return false;
        }
        if (this.f6431Cixm && this.f6443MlCixm && m6487lCixm(menuItem)) {
            return true;
        }
        return this.f6448Cixm.m6763YbLdHgw(menuItem);
    }

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    public void m6593hKqkFVOXo(SavedState savedState) {
        Bundle bundle;
        if (this.f6417zyhKq != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (savedState == null || (bundle = savedState.f6493hKqkFVOX) == null) {
            bundle = null;
        }
        this.f6436EcrQTnpuWeUz = bundle;
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public void m6594fZsNJMl(Menu menu) {
    }

    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ, reason: contains not printable characters */
    public void m6595hKqkFVOX(float f) {
        m6499lCixm().f6481ixm = f;
    }

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public void m6596qkFVOXoBRS(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.f6448Cixm.m6798VOXoBRSAa(parcelable);
        this.f6448Cixm.m6724zyhKqkFVO();
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public boolean m6597OXoBRSAaYbLdHg(MenuItem menuItem) {
        if (this.f6451tfZsNJMlCixm) {
            return false;
        }
        if (m6577Cixm(menuItem)) {
            return true;
        }
        return this.f6448Cixm.m6794jtfZsNJMlC(menuItem);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
    public void mo6466oBRSAaYbLdHgwGPD(Context context) {
        this.f6426SAaYbLdH = true;
        FragmentHostCallback fragmentHostCallback = this.f6430YbLdHgwGPDjtfZsN;
        Activity activityM6656YbLdHgwGPDjtfZsN = fragmentHostCallback == null ? null : fragmentHostCallback.m6656YbLdHgwGPDjtfZsN();
        if (activityM6656YbLdHgwGPDjtfZsN != null) {
            this.f6426SAaYbLdH = false;
            m6539HgwGPDjtf(activityM6656YbLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final boolean m6598oBRSAaYb() {
        FragmentManager fragmentManager = this.f6417zyhKq;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.m6747RSAaYbLdHgwGPDjt();
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public boolean m6599jtfZsNJMl() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return false;
        }
        return animationInfo.f6488xm;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ */
    public LayoutInflater mo6467x9b5a29ab(Bundle bundle) {
        return m6513zyhKqkFVO(bundle);
    }

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public final void m6600gwGPDjtfZ() {
        if (FragmentManager.m6685fZsNJMl(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f6414Cixm != null) {
            m6496EcrQTnpuWeUzy(this.f6436EcrQTnpuWeUz);
        }
        this.f6436EcrQTnpuWeUz = null;
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final void m6601ZsNJMlCi(OnPreAttachedListener onPreAttachedListener) {
        if (this.f6455hKqkFVOX >= 0) {
            onPreAttachedListener.mo6604zyhKqkFVOX();
        } else {
            this.f6446Cixm.add(onPreAttachedListener);
        }
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public void m6602ixm(Menu menu) {
        if (this.f6451tfZsNJMlCixm) {
            return;
        }
        if (this.f6431Cixm && this.f6443MlCixm) {
            m6594fZsNJMl(menu);
        }
        this.f6448Cixm.m6711OXoBRS(menu);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int m6603hKqkFVOX() {
        AnimationInfo animationInfo = this.f6445JMlC;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f6473RSAaYb;
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.fragment.app.Fragment.SavedState.1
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

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Bundle f6493hKqkFVOX;

        public SavedState(Bundle bundle) {
            this.f6493hKqkFVOX = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.f6493hKqkFVOX);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f6493hKqkFVOX = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public void m6547hKqkFVOXoB() {
        this.f6448Cixm.m6715EcrQTnpuWeU();
        if (this.f6414Cixm != null && this.f6438qkFVOXoB.mo30zyhKqkFVOX().getState().m7087oBRSAaY(Lifecycle.State.CREATED)) {
            this.f6438qkFVOXoB.m6956EcrQTnpuWeUzy(Lifecycle.Event.ON_DESTROY);
        }
        this.f6455hKqkFVOX = 1;
        this.f6426SAaYbLdH = false;
        mo6456hKqkFVO();
        if (this.f6426SAaYbLdH) {
            LoaderManager.m7243EcrQTnpuWeUzy(this).mo7244ixm();
            this.f6447VOXoBRSAaYb = false;
        } else {
            throw new SuperNotCalledException("Fragment " + this + MQgzfL.qGkmd);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void mo6552puWeUzyhK(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f6444ixm));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f6450Cixm));
        printWriter.print(" mTag=");
        printWriter.println(this.f6420LdHgwGPDjtfZ);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f6455hKqkFVOX);
        printWriter.print(NucPvexsjct.mPIkFobFnPQ);
        printWriter.print(this.f6449jtfZsNJMlC);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f6433sNJMlCixm);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f6422XoBRSAaYbLdHgw);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f6425eUzyhK);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f6439YbLdHgw);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f6415OXoBRS);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f6451tfZsNJMlCixm);
        printWriter.print(" mDetached=");
        printWriter.print(this.f6437YbLdHgwG);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f6443MlCixm);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f6431Cixm);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f6403vIEcrQTnpuWeU);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f6424kFVOXoBRSAaY);
        if (this.f6417zyhKq != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f6417zyhKq);
        }
        if (this.f6430YbLdHgwGPDjtfZsN != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f6430YbLdHgwGPDjtfZsN);
        }
        if (this.f6428x6428a58a != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f6428x6428a58a);
        }
        if (this.f6423zyhKqkFVO != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f6423zyhKqkFVO);
        }
        if (this.f6436EcrQTnpuWeUz != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f6436EcrQTnpuWeUz);
        }
        if (this.f6419VOXoBRSAa != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f6419VOXoBRSAa);
        }
        if (this.f6421RSAaY != null) {
            printWriter.print(str);
            printWriter.print(MQgzfL.WAPmrqni);
            printWriter.println(this.f6421RSAaY);
        }
        Fragment fragmentM6590tfZsNJMlCixm = m6590tfZsNJMlCixm(false);
        if (fragmentM6590tfZsNJMlCixm != null) {
            printWriter.print(str);
            printWriter.print(xBrkh.hsNWgeufIFL);
            printWriter.print(fragmentM6590tfZsNJMlCixm);
            printWriter.print(heJnkK.PPuhTOg);
            printWriter.println(this.f6418EcrQTnpuWeU);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(m6512XoBRSAaYbLdHgw());
        if (m6571xm() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m6571xm());
        }
        if (m6603hKqkFVOX() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(m6603hKqkFVOX());
        }
        if (m6519eUzyhK() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(m6519eUzyhK());
        }
        if (m6532OXoBRSAa() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(m6532OXoBRSAa());
        }
        if (this.f6440zyhK != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f6440zyhK);
        }
        if (this.f6414Cixm != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f6414Cixm);
        }
        if (m6580zyhKqkFVOX() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m6580zyhKqkFVOX());
        }
        if (m6518lCixm() != null) {
            LoaderManager.m7243EcrQTnpuWeUzy(this).mo7245zyhKqkFVOX(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f6448Cixm + ":");
        this.f6448Cixm.m6761YbLdHgwG(str + "  ", fileDescriptor, printWriter, strArr);
    }
}
