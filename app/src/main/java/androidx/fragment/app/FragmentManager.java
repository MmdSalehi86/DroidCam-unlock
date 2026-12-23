package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.util.Consumer;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.R;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.p000activity.OnBackPressedCallback;
import androidx.p000activity.OnBackPressedDispatcher;
import androidx.p000activity.OnBackPressedDispatcherOwner;
import androidx.p000activity.result.ActivityResult;
import androidx.p000activity.result.ActivityResultCallback;
import androidx.p000activity.result.ActivityResultLauncher;
import androidx.p000activity.result.ActivityResultRegistry;
import androidx.p000activity.result.ActivityResultRegistryOwner;
import androidx.p000activity.result.IntentSenderRequest;
import androidx.p000activity.result.contract.ActivityResultContract;
import androidx.p000activity.result.contract.ActivityResultContracts;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleEventObserver;
import androidx.p002lifecycle.LifecycleOwner;
import androidx.p002lifecycle.ViewModelStore;
import androidx.p002lifecycle.ViewModelStoreOwner;
import androidx.p003savedstate.SavedStateRegistry;
import androidx.p003savedstate.SavedStateRegistryOwner;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager implements FragmentResultOwner {

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static boolean f6526YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f6527EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public ActivityResultLauncher f6529lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ArrayList f6530RSAaYb;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public ArrayList f6532xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public ArrayList f6534OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f6537EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f6540XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ActivityResultLauncher f6541zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f6543eUzyhK;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public FragmentContainer f6545sNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f6547OXoBRSAa;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ArrayList f6549qkFVOXoB;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public FragmentStrictMode.Policy f6550sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f6551Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public ArrayList f6555YbLdHgw;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public Fragment f6561AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public FragmentHostCallback f6563xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public OnBackPressedDispatcher f6564qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ArrayList f6567oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public FragmentManagerViewModel f6568VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public ActivityResultLauncher f6569jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Fragment f6570hKqkFVOX;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayList f6557zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final FragmentStore f6553ixm = new FragmentStore();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final FragmentLayoutInflaterFactory f6562jtfZsNJMlC = new FragmentLayoutInflaterFactory(this);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final OnBackPressedCallback f6556puWeUzyhK = new OnBackPressedCallback(false) { // from class: androidx.fragment.app.FragmentManager.1
        @Override // androidx.p000activity.OnBackPressedCallback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo62RSAaYb() {
            FragmentManager.this.m6719JMlC();
        }
    };

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AtomicInteger f6535lCixm = new AtomicInteger();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Map f6531fZsNJMl = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Map f6558YbLdHgwGPDjtfZsN = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Map f6528DjtfZs = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final FragmentLifecycleCallbacksDispatcher f6560zyhKq = new FragmentLifecycleCallbacksDispatcher(this);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final CopyOnWriteArrayList f6548RSAaYbLdHgwGP = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final Consumer f6533EcrQTnpuWeU = new Consumer() { // from class: com.dev47apps.obsdroidcam.ỪµⰣñ㥹å㑻iᑗx㣿mᐍË㮹ëᦲᗉᄄ㖄㨠㭪ᒅⲫጁᰟ㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ㴼㰍ቚᴨ㞘
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.m6684oBRSAaY(this.f21785hKqkFVOX, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Consumer f6566zyhKqkFVOX = new Consumer() { // from class: com.dev47apps.obsdroidcam.㝎f㵋ÁᾛàⰊZ㕎è㣌ÙᏬsᆃNṵJⴶÀ㶯ð㷊Mᗨé㝧ú㻋lᮟþ㻫ùᬧòḪÿḽCᴇµㇱñᾢå㧫i㴁xᢗm㥌Ë㛛ë㚯ᗭⰮᡌⵀၐ㬻
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.m6680zyhKqkFVOX(this.f22929hKqkFVOX, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Consumer f6565OXoBRSAaYbL = new Consumer() { // from class: com.dev47apps.obsdroidcam.ⅺY㒸ÐḔbḁÓ㴙LⅠd㒤H㱞ìᩊg㑕w㛇á㑛GᅦP㸹D
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.m6675RSAaYb(this.f22009hKqkFVOX, (MultiWindowModeChangedInfo) obj);
        }
    };

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Consumer f6546DjtfZsNJMl = new Consumer() { // from class: com.dev47apps.obsdroidcam.ⱧÈₐÉⷛÚ㥊z㚌ûᤐyⶣÅῸÃ㗒Äⵂï㢎Ý㟤h㮵ôⵣK㦽ÏủÂᖂqᆠÍኝkᯍFᱫV㧇ç㫿OᵯÕ㶏ØᖫX㽁Þḋö
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            FragmentManager.m6678ixm(this.f22073hKqkFVOX, (PictureInPictureModeChangedInfo) obj);
        }
    };

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final MenuProvider f6552ixm = new MenuProvider() { // from class: androidx.fragment.app.FragmentManager.2
        @Override // androidx.core.view.MenuProvider
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo4873EcrQTnpuWeUzy(Menu menu) {
            FragmentManager.this.m6711OXoBRS(menu);
        }

        @Override // androidx.core.view.MenuProvider
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo4874RSAaYb(Menu menu) {
            FragmentManager.this.m6714zyhKq(menu);
        }

        @Override // androidx.core.view.MenuProvider
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo4875ixm(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.m6700lCixm(menu, menuInflater);
        }

        @Override // androidx.core.view.MenuProvider
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo4876zyhKqkFVOX(MenuItem menuItem) {
            return FragmentManager.this.m6763YbLdHgw(menuItem);
        }
    };

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f6542lCixm = -1;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public FragmentFactory f6554EcrQTnpuWeUz = null;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public FragmentFactory f6538VOXoBRSAa = new FragmentFactory() { // from class: androidx.fragment.app.FragmentManager.3
        @Override // androidx.fragment.app.FragmentFactory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Fragment mo6653zyhKqkFVOX(ClassLoader classLoader, String str) {
            return FragmentManager.this.m6707LdHgwGPDj().m6633jtfZsNJMlC(FragmentManager.this.m6707LdHgwGPDj().m6654RSAaYbLdHgwGP(), str, null);
        }
    };

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public SpecialEffectsControllerFactory f6539RSAaY = null;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public SpecialEffectsControllerFactory f6559LdHgwGPDjtfZsNJM = new SpecialEffectsControllerFactory() { // from class: androidx.fragment.app.FragmentManager.4
        @Override // androidx.fragment.app.SpecialEffectsControllerFactory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public SpecialEffectsController mo6806zyhKqkFVOX(ViewGroup viewGroup) {
            return new DefaultSpecialEffectsController(viewGroup);
        }
    };

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ArrayDeque f6544ZsNJMlCixm = new ArrayDeque();

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public Runnable f6536zyhKq = new Runnable() { // from class: androidx.fragment.app.FragmentManager.5
        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.m6773MlCixm(true);
        }
    };

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$6, reason: invalid class name */
    class AnonymousClass6 implements LifecycleEventObserver {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final /* synthetic */ Lifecycle f6577VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final /* synthetic */ FragmentManager f6578RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ FragmentResultListener f6579EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ String f6580hKqkFVOX;

        @Override // androidx.p002lifecycle.LifecycleEventObserver
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Bundle bundle;
            if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) this.f6578RSAaY.f6558YbLdHgwGPDjtfZsN.get(this.f6580hKqkFVOX)) != null) {
                this.f6579EcrQTnpuWeUz.mo6827zyhKqkFVOX(this.f6580hKqkFVOX, bundle);
                this.f6578RSAaY.m6782xm(this.f6580hKqkFVOX);
            }
            if (event == Lifecycle.Event.ON_DESTROY) {
                this.f6577VOXoBRSAa.mo7080ixm(this);
                this.f6578RSAaY.f6528DjtfZs.remove(this.f6580hKqkFVOX);
            }
        }
    }

    public interface BackStackEntry {
    }

    public class ClearBackStackState implements OpGenerator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ FragmentManager f6585EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f6586zyhKqkFVOX;

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo6409zyhKqkFVOX(ArrayList arrayList, ArrayList arrayList2) {
            return this.f6585EcrQTnpuWeUzy.m6756ixm(arrayList, arrayList2, this.f6586zyhKqkFVOX);
        }
    }

    public static class FragmentIntentSenderContract extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
        @Override // androidx.p000activity.result.contract.ActivityResultContract
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Intent mo154zyhKqkFVOX(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = intentSenderRequest.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.Builder(intentSenderRequest.getIntentSender()).m146EcrQTnpuWeUzy(null).m147ixm(intentSenderRequest.getFlagsValues(), intentSenderRequest.getFlagsMask()).m148zyhKqkFVOX();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // androidx.p000activity.result.contract.ActivityResultContract
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ActivityResult mo153ixm(int i, Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    public static abstract class FragmentLifecycleCallbacks {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m6811EcrQTnpuWeUzy(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m6812DjtfZs(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m6813RSAaYb(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m6814fZsNJMl(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m6815lCixm(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void mo6816qkFVOXoB(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m6817ixm(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m6818puWeUzyhK(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m6819zyhKqkFVOX(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m6820YbLdHgwGPDjtfZsN(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m6821zyhKq(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m6822jtfZsNJMlC(FragmentManager fragmentManager, Fragment fragment) {
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m6823qkFVOXoBRSAaY(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m6824oBRSAaY(FragmentManager fragmentManager, Fragment fragment) {
        }
    }

    public static class LifecycleAwareResultListener implements FragmentResultListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final FragmentResultListener f6589zyhKqkFVOX;

        @Override // androidx.fragment.app.FragmentResultListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo6827zyhKqkFVOX(String str, Bundle bundle) {
            this.f6589zyhKqkFVOX.mo6827zyhKqkFVOX(str, bundle);
        }
    }

    public interface OnBackStackChangedListener {
        void onBackStackChanged();
    }

    public interface OpGenerator {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        boolean mo6409zyhKqkFVOX(ArrayList arrayList, ArrayList arrayList2);
    }

    public class PopBackStackState implements OpGenerator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f6590EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f6592ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f6593zyhKqkFVOX;

        public PopBackStackState(String str, int i, int i2) {
            this.f6593zyhKqkFVOX = str;
            this.f6590EcrQTnpuWeUzy = i;
            this.f6592ixm = i2;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo6409zyhKqkFVOX(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.f6570hKqkFVOX;
            if (fragment == null || this.f6590EcrQTnpuWeUzy >= 0 || this.f6593zyhKqkFVOX != null || !fragment.m6544ixm().m6783sNJMlCi()) {
                return FragmentManager.this.m6738xad4fce11(arrayList, arrayList2, this.f6593zyhKqkFVOX, this.f6590EcrQTnpuWeUzy, this.f6592ixm);
            }
            return false;
        }
    }

    public class RestoreBackStackState implements OpGenerator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ FragmentManager f6594EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f6595zyhKqkFVOX;

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo6409zyhKqkFVOX(ArrayList arrayList, ArrayList arrayList2) {
            return this.f6594EcrQTnpuWeUzy.m6760ZsNJMlCixm(arrayList, arrayList2, this.f6595zyhKqkFVOX);
        }
    }

    public class SaveBackStackState implements OpGenerator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ FragmentManager f6596EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f6597zyhKqkFVOX;

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo6409zyhKqkFVOX(ArrayList arrayList, ArrayList arrayList2) {
            return this.f6596EcrQTnpuWeUzy.m6710xa7fb02d5(arrayList, arrayList2, this.f6597zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ void m6675RSAaYb(FragmentManager fragmentManager, MultiWindowModeChangedInfo multiWindowModeChangedInfo) {
        if (fragmentManager.m6712kFVOXoB()) {
            fragmentManager.m6723XoBRSAaYbLdHgw(multiWindowModeChangedInfo.getIsInMultiWindowMode(), false);
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static FragmentManager m6676x30d4d93a(View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentM6677AaYbLdH = m6677AaYbLdH(view);
        if (fragmentM6677AaYbLdH != null) {
            if (fragmentM6677AaYbLdH.m6493Cixm()) {
                return fragmentM6677AaYbLdH.m6544ixm();
            }
            throw new IllegalStateException("The Fragment " + fragmentM6677AaYbLdH + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.m6619YbLdHgwGPDjtfZsN();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static Fragment m6677AaYbLdH(View view) {
        while (view != null) {
            Fragment fragmentM6686x9b5a29ab = m6686x9b5a29ab(view);
            if (fragmentM6686x9b5a29ab != null) {
                return fragmentM6686x9b5a29ab;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ void m6678ixm(FragmentManager fragmentManager, PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo) {
        if (fragmentManager.m6712kFVOXoB()) {
            fragmentManager.m6752sNJMlCixm(pictureInPictureModeChangedInfo.getIsInPictureInPictureMode(), false);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m6680zyhKqkFVOX(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.m6712kFVOXoB() && num.intValue() == 80) {
            fragmentManager.m6754Cixm(false);
        }
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static void m6681zyhK(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        while (i < i2) {
            BackStackRecord backStackRecord = (BackStackRecord) arrayList.get(i);
            if (((Boolean) arrayList2.get(i)).booleanValue()) {
                backStackRecord.m6403lCixm(-1);
                backStackRecord.m6400VOXoBRSAa();
            } else {
                backStackRecord.m6403lCixm(1);
                backStackRecord.m6407EcrQTnpuWeUz();
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ void m6684oBRSAaY(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.m6712kFVOXoB()) {
            fragmentManager.m6770LdHgwGPDjtfZsNJM(configuration, false);
        }
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public static boolean m6685fZsNJMl(int i) {
        return f6526YbLdHgwGPDjtfZsN || Log.isLoggable("FragmentManager", i);
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public static Fragment m6686x9b5a29ab(View view) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public static int m6687ixm(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i == 8194) {
            return 4097;
        }
        if (i == 8197) {
            return 4100;
        }
        if (i != 4099) {
            return i != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f6561AaYbLdHgwGPDjtfZ;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f6561AaYbLdHgwGPDjtfZ)));
            sb.append("}");
        } else {
            FragmentHostCallback fragmentHostCallback = this.f6563xm;
            if (fragmentHostCallback != null) {
                sb.append(fragmentHostCallback.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f6563xm)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public void m6688GPDjtfZsNJMl(int i, boolean z) {
        FragmentHostCallback fragmentHostCallback;
        if (this.f6563xm == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.f6542lCixm) {
            this.f6542lCixm = i;
            this.f6553ixm.m6897ixm();
            m6695RSAaYbLdHg();
            if (this.f6537EcrQTnpuWeU && (fragmentHostCallback = this.f6563xm) != null && this.f6542lCixm == 7) {
                fragmentHostCallback.mo6623VOXoBRSAa();
                this.f6537EcrQTnpuWeU = false;
            }
        }
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m6689vIEcrQTnpuWeU() {
        Iterator it = m6739sNJMlCixm().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).m6972fZsNJMl();
        }
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public FragmentStore m6690yhKqkFVOX() {
        return this.f6553ixm;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean m6691RSAaYbLdHg() {
        boolean zM6773MlCixm = m6773MlCixm(true);
        m6801oBRSAaYb();
        return zM6773MlCixm;
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final ViewGroup m6692yhKqkFVOXoB(Fragment fragment) {
        ViewGroup viewGroup = fragment.f6440zyhK;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.f6450Cixm > 0 && this.f6545sNJMlCixm.mo6470fZsNJMl()) {
            View viewMo6471qkFVOXoBRSAaY = this.f6545sNJMlCixm.mo6471qkFVOXoBRSAaY(fragment.f6450Cixm);
            if (viewMo6471qkFVOXoBRSAaY instanceof ViewGroup) {
                return (ViewGroup) viewMo6471qkFVOXoBRSAaY;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m6693DjtfZs(Fragment fragment) {
        this.f6568VOXoBRSAaYb.m6840jtfZsNJMlC(fragment);
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public void m6694sNJMl() {
        if (this.f6563xm == null) {
            return;
        }
        this.f6551Cixm = false;
        this.f6540XoBRSAaYbLdHgw = false;
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(false);
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null) {
                fragment.m6550qkFVOXoB();
            }
        }
    }

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public final void m6695RSAaYbLdHg() {
        Iterator it = this.f6553ixm.m6902YbLdHgwGPDjtfZsN().iterator();
        while (it.hasNext()) {
            m6781sNJMlCixm((FragmentStateManager) it.next());
        }
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public void m6696GPDjtfZsNJ() {
        synchronized (this.f6557zyhKqkFVOX) {
            try {
                if (this.f6557zyhKqkFVOX.size() == 1) {
                    this.f6563xm.m6657zyhKqkFVOX().removeCallbacks(this.f6536zyhKq);
                    this.f6563xm.m6657zyhKqkFVOX().post(this.f6536zyhKq);
                    m6718gwGPDjtfZsNJ();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public Fragment m6697hKqkFVOXoB(String str) {
        return this.f6553ixm.m6900puWeUzyhK(str);
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final boolean m6698lCixm(String str, int i, int i2) {
        m6773MlCixm(false);
        m6749Cixm(true);
        Fragment fragment = this.f6570hKqkFVOX;
        if (fragment != null && i < 0 && str == null && fragment.m6544ixm().m6783sNJMlCi()) {
            return true;
        }
        boolean zM6738xad4fce11 = m6738xad4fce11(this.f6555YbLdHgw, this.f6534OXoBRS, str, i, i2);
        if (zM6738xad4fce11) {
            this.f6527EcrQTnpuWeUzy = true;
            try {
                m6709xb6ca75cb(this.f6555YbLdHgw, this.f6534OXoBRS);
                m6741DjtfZsNJMl();
            } catch (Throwable th) {
                m6741DjtfZsNJMl();
                throw th;
            }
        }
        m6718gwGPDjtfZsNJ();
        m6796tfZsNJMlCixm();
        this.f6553ixm.m6884EcrQTnpuWeUzy();
        return zM6738xad4fce11;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int m6699fZsNJMlCixm() {
        ArrayList arrayList = this.f6530RSAaYb;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean m6700lCixm(Menu menu, MenuInflater menuInflater) {
        if (this.f6542lCixm < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null && m6766npuWeUzy(fragment) && fragment.m6528xad4fce11(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f6567oBRSAaY != null) {
            for (int i = 0; i < this.f6567oBRSAaY.size(); i++) {
                Fragment fragment2 = (Fragment) this.f6567oBRSAaY.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.m6504fZsNJMlCix();
                }
            }
        }
        this.f6567oBRSAaY = arrayList;
        return z;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public Fragment m6701EcrQTnpuW(int i) {
        return this.f6553ixm.m6907qkFVOXoBRSAaY(i);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public void m6702(OpGenerator opGenerator, boolean z) {
        if (!z) {
            if (this.f6563xm == null) {
                if (!this.f6543eUzyhK) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m6784OXoBRSAaYbL();
        }
        synchronized (this.f6557zyhKqkFVOX) {
            try {
                if (this.f6563xm == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f6557zyhKqkFVOX.add(opGenerator);
                    m6696GPDjtfZsNJ();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public boolean m6703lCixm() {
        return this.f6543eUzyhK;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public FragmentStateManager m6704fZsNJMl(Fragment fragment) {
        String str = fragment.f6416AaYbLdH;
        if (str != null) {
            FragmentStrictMode.m7005puWeUzyhK(fragment, str);
        }
        if (m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        FragmentStateManager fragmentStateManagerM6804hKqkFVOX = m6804hKqkFVOX(fragment);
        fragment.f6417zyhKq = this;
        this.f6553ixm.m6908OXoBRSAaYbL(fragmentStateManagerM6804hKqkFVOX);
        if (!fragment.f6437YbLdHgwG) {
            this.f6553ixm.m6901zyhKqkFVOX(fragment);
            fragment.f6425eUzyhK = false;
            if (fragment.f6414Cixm == null) {
                fragment.f6407hKqkFVOXoB = false;
            }
            if (m6765EcrQTnpuWeUzy(fragment)) {
                this.f6537EcrQTnpuWeU = true;
            }
        }
        return fragmentStateManagerM6804hKqkFVOX;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m6705xb13f1487(Fragment fragment) {
        if (fragment == null || !fragment.equals(m6727kFVOXoBRSAaY(fragment.f6449jtfZsNJMlC))) {
            return;
        }
        fragment.m6480GPDjtfZsNJ();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public FragmentTransaction m6706EcrQTnpuWeU() {
        return new BackStackRecord(this);
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public FragmentHostCallback m6707LdHgwGPDj() {
        return this.f6563xm;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m6708Cixm(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = ((BackStackRecord) arrayList.get(i)).f6680OXoBRSAaYbL;
        ArrayList arrayList3 = this.f6532xb13f1487;
        if (arrayList3 == null) {
            this.f6532xb13f1487 = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f6532xb13f1487.addAll(this.f6553ixm.m6895RSAaYbLdHgwGP());
        Fragment fragmentM6717fZsNJMlCix = m6717fZsNJMlCix();
        boolean z2 = false;
        for (int i3 = i; i3 < i2; i3++) {
            BackStackRecord backStackRecord = (BackStackRecord) arrayList.get(i3);
            fragmentM6717fZsNJMlCix = !((Boolean) arrayList2.get(i3)).booleanValue() ? backStackRecord.m6401RSAaY(this.f6532xb13f1487, fragmentM6717fZsNJMlCix) : backStackRecord.m6402zyhKqkFVO(this.f6532xb13f1487, fragmentM6717fZsNJMlCix);
            z2 = z2 || backStackRecord.f6669lCixm;
        }
        this.f6532xb13f1487.clear();
        if (!z && this.f6542lCixm >= 1) {
            for (int i4 = i; i4 < i2; i4++) {
                ArrayList arrayList4 = ((BackStackRecord) arrayList.get(i4)).f6673ixm;
                int size = arrayList4.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList4.get(i5);
                    i5++;
                    Fragment fragment = ((FragmentTransaction.Op) obj).f6683EcrQTnpuWeUzy;
                    if (fragment != null && fragment.f6417zyhKq != null) {
                        this.f6553ixm.m6908OXoBRSAaYbL(m6804hKqkFVOX(fragment));
                    }
                }
            }
        }
        m6681zyhK(arrayList, arrayList2, i, i2);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        for (int i6 = i; i6 < i2; i6++) {
            BackStackRecord backStackRecord2 = (BackStackRecord) arrayList.get(i6);
            if (zBooleanValue) {
                for (int size2 = backStackRecord2.f6673ixm.size() - 1; size2 >= 0; size2--) {
                    Fragment fragment2 = ((FragmentTransaction.Op) backStackRecord2.f6673ixm.get(size2)).f6683EcrQTnpuWeUzy;
                    if (fragment2 != null) {
                        m6804hKqkFVOX(fragment2).m6870qkFVOXoB();
                    }
                }
            } else {
                ArrayList arrayList5 = backStackRecord2.f6673ixm;
                int size3 = arrayList5.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj2 = arrayList5.get(i7);
                    i7++;
                    Fragment fragment3 = ((FragmentTransaction.Op) obj2).f6683EcrQTnpuWeUzy;
                    if (fragment3 != null) {
                        m6804hKqkFVOX(fragment3).m6870qkFVOXoB();
                    }
                }
            }
        }
        m6688GPDjtfZsNJMl(this.f6542lCixm, true);
        for (SpecialEffectsController specialEffectsController : m6779AaYbLdHgwGPDjtfZ(arrayList, i, i2)) {
            specialEffectsController.m6981OXoBRSAaYbL(zBooleanValue);
            specialEffectsController.m6973EcrQTnpuWeU();
            specialEffectsController.m6980qkFVOXoBRSAaY();
        }
        while (i < i2) {
            BackStackRecord backStackRecord3 = (BackStackRecord) arrayList.get(i);
            if (((Boolean) arrayList2.get(i)).booleanValue() && backStackRecord3.f6317xm >= 0) {
                backStackRecord3.f6317xm = -1;
            }
            backStackRecord3.m6415jtfZsNJMlC();
            i++;
        }
        if (z2) {
            m6732npuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final void m6709xb6ca75cb(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((BackStackRecord) arrayList.get(i)).f6680OXoBRSAaYbL) {
                if (i2 != i) {
                    m6708Cixm(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((BackStackRecord) arrayList.get(i2)).f6680OXoBRSAaYbL) {
                        i2++;
                    }
                }
                m6708Cixm(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            m6708Cixm(arrayList, arrayList2, i2, size);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public boolean m6710xa7fb02d5(ArrayList arrayList, ArrayList arrayList2, String str) {
        int i;
        int i2;
        int iM6785JMlC = m6785JMlC(str, -1, true);
        int i3 = 0;
        if (iM6785JMlC < 0) {
            return false;
        }
        for (int i4 = iM6785JMlC; i4 < this.f6530RSAaYb.size(); i4++) {
            BackStackRecord backStackRecord = (BackStackRecord) this.f6530RSAaYb.get(i4);
            if (!backStackRecord.f6680OXoBRSAaYbL) {
                m6803ZsNJMlCi(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + backStackRecord + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        int i5 = iM6785JMlC;
        while (i5 < this.f6530RSAaYb.size()) {
            BackStackRecord backStackRecord2 = (BackStackRecord) this.f6530RSAaYb.get(i5);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            ArrayList arrayList3 = backStackRecord2.f6673ixm;
            int size = arrayList3.size();
            int i6 = i3;
            while (i6 < size) {
                Object obj = arrayList3.get(i6);
                i6++;
                FragmentTransaction.Op op = (FragmentTransaction.Op) obj;
                Fragment fragment = op.f6683EcrQTnpuWeUzy;
                if (fragment != null) {
                    if (op.f6686ixm) {
                        int i7 = op.f6688zyhKqkFVOX;
                        i = i5;
                        if (i7 == 1 || i7 == 2 || i7 == 8) {
                        }
                        i2 = op.f6688zyhKqkFVOX;
                        if (i2 != 1 || i2 == 2) {
                            hashSet3.add(fragment);
                        }
                        i5 = i;
                    } else {
                        i = i5;
                    }
                    hashSet.add(fragment);
                    hashSet2.add(fragment);
                    i2 = op.f6688zyhKqkFVOX;
                    if (i2 != 1) {
                        hashSet3.add(fragment);
                    } else {
                        hashSet3.add(fragment);
                    }
                    i5 = i;
                }
            }
            int i8 = i5;
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append("saveBackStack(\"");
                sb.append(str);
                sb.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sb.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sb.append(" in ");
                sb.append(backStackRecord2);
                sb.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                m6803ZsNJMlCi(new IllegalArgumentException(sb.toString()));
            }
            i5 = i8 + 1;
            i3 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.f6403vIEcrQTnpuWeU) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must not contain retained fragments. Found ");
                sb2.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb2.append("fragment ");
                sb2.append(fragment2);
                m6803ZsNJMlCi(new IllegalArgumentException(sb2.toString()));
            }
            for (Fragment fragment3 : fragment2.f6448Cixm.m6762qkFVOXoB()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList4.add(((Fragment) it.next()).f6449jtfZsNJMlC);
        }
        ArrayList arrayList5 = new ArrayList(this.f6530RSAaYb.size() - iM6785JMlC);
        for (int i9 = iM6785JMlC; i9 < this.f6530RSAaYb.size(); i9++) {
            arrayList5.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList4, arrayList5);
        for (int size2 = this.f6530RSAaYb.size() - 1; size2 >= iM6785JMlC; size2--) {
            BackStackRecord backStackRecord3 = (BackStackRecord) this.f6530RSAaYb.remove(size2);
            BackStackRecord backStackRecord4 = new BackStackRecord(backStackRecord3);
            backStackRecord4.m6414xm();
            arrayList5.set(size2 - iM6785JMlC, new BackStackRecordState(backStackRecord4));
            backStackRecord3.f6315sNJMlCixm = true;
            arrayList.add(backStackRecord3);
            arrayList2.add(Boolean.TRUE);
        }
        this.f6531fZsNJMl.put(str, backStackState);
        return true;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m6711OXoBRS(Menu menu) {
        if (this.f6542lCixm < 1) {
            return;
        }
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null) {
                fragment.m6602ixm(menu);
            }
        }
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final boolean m6712kFVOXoB() {
        Fragment fragment = this.f6561AaYbLdHgwGPDjtfZ;
        if (fragment == null) {
            return true;
        }
        return fragment.m6493Cixm() && this.f6561AaYbLdHgwGPDjtfZ.m6542Cixm().m6712kFVOXoB();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m6713lCixm(BackStackRecord backStackRecord) {
        if (this.f6530RSAaYb == null) {
            this.f6530RSAaYb = new ArrayList();
        }
        this.f6530RSAaYb.add(backStackRecord);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean m6714zyhKq(Menu menu) {
        boolean z = false;
        if (this.f6542lCixm < 1) {
            return false;
        }
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null && m6766npuWeUzy(fragment) && fragment.m6525fZsNJMlCixm(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m6715EcrQTnpuWeU() {
        m6774ixm(1);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m6716VOXoBRSAa() {
        this.f6551Cixm = false;
        this.f6540XoBRSAaYbLdHgw = false;
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(false);
        m6774ixm(4);
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public Fragment m6717fZsNJMlCix() {
        return this.f6570hKqkFVOX;
    }

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public final void m6718gwGPDjtfZsNJ() {
        synchronized (this.f6557zyhKqkFVOX) {
            try {
                if (this.f6557zyhKqkFVOX.isEmpty()) {
                    this.f6556puWeUzyhK.m63fZsNJMl(m6699fZsNJMlCixm() > 0 && m6737XoBRSAaYbLdH(this.f6561AaYbLdHgwGPDjtfZ));
                } else {
                    this.f6556puWeUzyhK.m63fZsNJMl(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public void m6719JMlC() {
        m6773MlCixm(true);
        if (this.f6556puWeUzyhK.getIsEnabled()) {
            m6783sNJMlCi();
        } else {
            this.f6564qkFVOXoBRSAaY.m86YbLdHgwGPDjtfZsN();
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public void m6720LdHgwGPDjtfZ() {
        m6774ixm(2);
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public Fragment m6721puWeUzyh() {
        return this.f6561AaYbLdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m6722RSAaY() {
        this.f6551Cixm = false;
        this.f6540XoBRSAaYbLdHgw = false;
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(false);
        m6774ixm(0);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m6723XoBRSAaYbLdHgw(boolean z, boolean z2) {
        if (z2 && (this.f6563xm instanceof OnMultiWindowModeChangedProvider)) {
            m6803ZsNJMlCi(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null) {
                fragment.m6548ZsNJMlCixm(z);
                if (z2) {
                    fragment.f6448Cixm.m6723XoBRSAaYbLdHgw(z, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m6724zyhKqkFVO() {
        this.f6551Cixm = false;
        this.f6540XoBRSAaYbLdHgw = false;
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(false);
        m6774ixm(1);
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public void m6725NJMlC(FragmentContainerView fragmentContainerView) {
        View view;
        for (FragmentStateManager fragmentStateManager : this.f6553ixm.m6902YbLdHgwGPDjtfZsN()) {
            Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
            if (fragmentM6875YbLdHgwGPDjtfZsN.f6450Cixm == fragmentContainerView.getId() && (view = fragmentM6875YbLdHgwGPDjtfZsN.f6414Cixm) != null && view.getParent() == null) {
                fragmentM6875YbLdHgwGPDjtfZsN.f6440zyhK = fragmentContainerView;
                fragmentStateManager.m6860EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public void m6726tfZsNJ(Fragment fragment) {
        if (fragment.f6422XoBRSAaYbLdHgw && m6765EcrQTnpuWeUzy(fragment)) {
            this.f6537EcrQTnpuWeU = true;
        }
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public Fragment m6727kFVOXoBRSAaY(String str) {
        return this.f6553ixm.m6905jtfZsNJMlC(str);
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public void m6728vIEcrQTnpuWeUz(FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z) {
        this.f6560zyhKq.m6664RSAaYbLdHgwGP(fragmentLifecycleCallbacks, z);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m6729lCixm() {
        boolean zM6835RSAaYbLdHgwGP;
        FragmentHostCallback fragmentHostCallback = this.f6563xm;
        if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            zM6835RSAaYbLdHgwGP = this.f6553ixm.m6888EcrQTnpuWeU().m6835RSAaYbLdHgwGP();
        } else {
            zM6835RSAaYbLdHgwGP = fragmentHostCallback.m6654RSAaYbLdHgwGP() instanceof Activity ? !((Activity) this.f6563xm.m6654RSAaYbLdHgwGP()).isChangingConfigurations() : true;
        }
        if (zM6835RSAaYbLdHgwGP) {
            Iterator it = this.f6531fZsNJMl.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).f6333hKqkFVOX.iterator();
                while (it2.hasNext()) {
                    this.f6553ixm.m6888EcrQTnpuWeU().m6837puWeUzyhK((String) it2.next());
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m6730eUzyhK(Fragment fragment) {
        Iterator it = this.f6548RSAaYbLdHgwGP.iterator();
        while (it.hasNext()) {
            ((FragmentOnAttachListener) it.next()).mo6622EcrQTnpuWeUzy(this, fragment);
        }
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public void m6731SAaYbLdH(OpGenerator opGenerator, boolean z) {
        if (z && (this.f6563xm == null || this.f6543eUzyhK)) {
            return;
        }
        m6749Cixm(z);
        if (opGenerator.mo6409zyhKqkFVOX(this.f6555YbLdHgw, this.f6534OXoBRS)) {
            this.f6527EcrQTnpuWeUzy = true;
            try {
                m6709xb6ca75cb(this.f6555YbLdHgw, this.f6534OXoBRS);
                m6741DjtfZsNJMl();
            } catch (Throwable th) {
                m6741DjtfZsNJMl();
                throw th;
            }
        }
        m6718gwGPDjtfZsNJ();
        m6796tfZsNJMlCixm();
        this.f6553ixm.m6884EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final void m6732npuWeUzy() {
        if (this.f6549qkFVOXoB != null) {
            for (int i = 0; i < this.f6549qkFVOXoB.size(); i++) {
                ((OnBackStackChangedListener) this.f6549qkFVOXoB.get(i)).onBackStackChanged();
            }
        }
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public boolean m6733TnpuWeUzyhK(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.m6515kFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public Fragment.SavedState m6734fZsNJMlCixm(Fragment fragment) {
        FragmentStateManager fragmentStateManagerM6903zyhKq = this.f6553ixm.m6903zyhKq(fragment.f6449jtfZsNJMlC);
        if (fragmentStateManagerM6903zyhKq == null || !fragmentStateManagerM6903zyhKq.m6875YbLdHgwGPDjtfZsN().equals(fragment)) {
            m6803ZsNJMlCi(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return fragmentStateManagerM6903zyhKq.m6880OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m6735ZsNJMlCixm() {
        this.f6543eUzyhK = true;
        m6773MlCixm(true);
        m6689vIEcrQTnpuWeU();
        m6729lCixm();
        m6774ixm(-1);
        Object obj = this.f6563xm;
        if (obj instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj).mo15lCixm(this.f6566zyhKqkFVOX);
        }
        Object obj2 = this.f6563xm;
        if (obj2 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj2).mo34OXoBRSAaYbL(this.f6533EcrQTnpuWeU);
        }
        Object obj3 = this.f6563xm;
        if (obj3 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj3).mo22sNJMlCixm(this.f6565OXoBRSAaYbL);
        }
        Object obj4 = this.f6563xm;
        if (obj4 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj4).mo29puWeUzyhK(this.f6546DjtfZsNJMl);
        }
        Object obj5 = this.f6563xm;
        if (obj5 instanceof MenuHost) {
            ((MenuHost) obj5).mo12RSAaYb(this.f6552ixm);
        }
        this.f6563xm = null;
        this.f6545sNJMlCixm = null;
        this.f6561AaYbLdHgwGPDjtfZ = null;
        if (this.f6564qkFVOXoBRSAaY != null) {
            this.f6556puWeUzyhK.m66puWeUzyhK();
            this.f6564qkFVOXoBRSAaY = null;
        }
        ActivityResultLauncher activityResultLauncher = this.f6569jtfZsNJMlC;
        if (activityResultLauncher != null) {
            activityResultLauncher.mo127ixm();
            this.f6541zyhKqkFVO.mo127ixm();
            this.f6529lCixm.mo127ixm();
        }
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public SpecialEffectsControllerFactory m6736hKqkFVO() {
        SpecialEffectsControllerFactory specialEffectsControllerFactory = this.f6539RSAaY;
        if (specialEffectsControllerFactory != null) {
            return specialEffectsControllerFactory;
        }
        Fragment fragment = this.f6561AaYbLdHgwGPDjtfZ;
        return fragment != null ? fragment.f6417zyhKq.m6736hKqkFVO() : this.f6559LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public boolean m6737XoBRSAaYbLdH(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.f6417zyhKq;
        return fragment.equals(fragmentManager.m6717fZsNJMlCix()) && m6737XoBRSAaYbLdH(fragmentManager.f6561AaYbLdHgwGPDjtfZ);
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public boolean m6738xad4fce11(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        int iM6785JMlC = m6785JMlC(str, i, (i2 & 1) != 0);
        if (iM6785JMlC < 0) {
            return false;
        }
        for (int size = this.f6530RSAaYb.size() - 1; size >= iM6785JMlC; size--) {
            arrayList.add((BackStackRecord) this.f6530RSAaYb.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final Set m6739sNJMlCixm() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f6553ixm.m6902YbLdHgwGPDjtfZsN().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((FragmentStateManager) it.next()).m6875YbLdHgwGPDjtfZsN().f6440zyhK;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.m6967RSAaYbLdHgwGP(viewGroup, m6736hKqkFVO()));
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public ViewModelStore m6740zyhKq(Fragment fragment) {
        return this.f6568VOXoBRSAaYb.m6839zyhKq(fragment);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m6741DjtfZsNJMl() {
        this.f6527EcrQTnpuWeUzy = false;
        this.f6534OXoBRS.clear();
        this.f6555YbLdHgw.clear();
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m6742x6428a58a() {
        this.f6551Cixm = false;
        this.f6540XoBRSAaYbLdHgw = false;
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(false);
        m6774ixm(5);
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public void m6743xb182ba07(Bundle bundle, String str, Fragment fragment) {
        if (fragment.f6417zyhKq != this) {
            m6803ZsNJMlCi(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.f6449jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m6744OXoBRSAa() {
        for (Fragment fragment : this.f6553ixm.m6885DjtfZs()) {
            if (fragment != null) {
                fragment.m6530zyhKq(fragment.m6515kFVOXoBRSAaY());
                fragment.f6448Cixm.m6744OXoBRSAa();
            }
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m6745YbLdHgwGPDjtfZsN() {
        m6718gwGPDjtfZsNJ();
        m6705xb13f1487(this.f6570hKqkFVOX);
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public final void m6746sNJMlCixm(Fragment fragment) {
        ViewGroup viewGroupM6692yhKqkFVOXoB = m6692yhKqkFVOXoB(fragment);
        if (viewGroupM6692yhKqkFVOXoB == null || fragment.m6571xm() + fragment.m6603hKqkFVOX() + fragment.m6519eUzyhK() + fragment.m6532OXoBRSAa() <= 0) {
            return;
        }
        int i = R.id.visible_removing_fragment_view_tag;
        if (viewGroupM6692yhKqkFVOXoB.getTag(i) == null) {
            viewGroupM6692yhKqkFVOXoB.setTag(i, fragment);
        }
        ((Fragment) viewGroupM6692yhKqkFVOXoB.getTag(i)).m6511YbLdHgwGPDjtf(fragment.m6512XoBRSAaYbLdHgw());
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public boolean m6747RSAaYbLdHgwGPDjt() {
        return this.f6551Cixm || this.f6540XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m6748RSAaYbLdHgwGP(Fragment fragment) {
        if (m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.f6437YbLdHgwG) {
            fragment.f6437YbLdHgwG = false;
            if (fragment.f6422XoBRSAaYbLdHgw) {
                return;
            }
            this.f6553ixm.m6901zyhKqkFVOX(fragment);
            if (m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (m6765EcrQTnpuWeUzy(fragment)) {
                this.f6537EcrQTnpuWeU = true;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m6750qkFVOXoB() {
        return this.f6535lCixm.getAndIncrement();
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public FragmentContainer m6751HgwGPDjtf() {
        return this.f6545sNJMlCixm;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m6752sNJMlCixm(boolean z, boolean z2) {
        if (z2 && (this.f6563xm instanceof OnPictureInPictureModeChangedProvider)) {
            m6803ZsNJMlCi(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null) {
                fragment.m6495xa7fb02d5(z);
                if (z2) {
                    fragment.f6448Cixm.m6752sNJMlCixm(z, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public void m6753MlCixm(Fragment fragment) {
        if (m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.f6451tfZsNJMlCixm) {
            fragment.f6451tfZsNJMlCixm = false;
            fragment.f6407hKqkFVOXoB = !fragment.f6407hKqkFVOXoB;
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m6754Cixm(boolean z) {
        if (z && (this.f6563xm instanceof OnTrimMemoryProvider)) {
            m6803ZsNJMlCi(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null) {
                fragment.m6522npuWeUzy();
                if (z) {
                    fragment.f6448Cixm.m6754Cixm(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final boolean m6755xm(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f6557zyhKqkFVOX) {
            if (this.f6557zyhKqkFVOX.isEmpty()) {
                return false;
            }
            try {
                int size = this.f6557zyhKqkFVOX.size();
                boolean zMo6409zyhKqkFVOX = false;
                for (int i = 0; i < size; i++) {
                    zMo6409zyhKqkFVOX |= ((OpGenerator) this.f6557zyhKqkFVOX.get(i)).mo6409zyhKqkFVOX(arrayList, arrayList2);
                }
                this.f6557zyhKqkFVOX.clear();
                this.f6563xm.m6657zyhKqkFVOX().removeCallbacks(this.f6536zyhKq);
                return zMo6409zyhKqkFVOX;
            } catch (Throwable th) {
                this.f6557zyhKqkFVOX.clear();
                this.f6563xm.m6657zyhKqkFVOX().removeCallbacks(this.f6536zyhKq);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m6756ixm(ArrayList arrayList, ArrayList arrayList2, String str) {
        if (m6760ZsNJMlCixm(arrayList, arrayList2, str)) {
            return m6738xad4fce11(arrayList, arrayList2, str, -1, 1);
        }
        return false;
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public boolean m6757qkFVOXoBRSAaY(int i) {
        return this.f6542lCixm >= i;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m6758EcrQTnpuWeUz(Fragment fragment) {
        if (m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.f6437YbLdHgwG) {
            return;
        }
        fragment.f6437YbLdHgwG = true;
        if (fragment.f6422XoBRSAaYbLdHgw) {
            if (m6685fZsNJMl(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f6553ixm.m6892lCixm(fragment);
            if (m6765EcrQTnpuWeUzy(fragment)) {
                this.f6537EcrQTnpuWeU = true;
            }
            m6746sNJMlCixm(fragment);
        }
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public void m6759hKqkFVOXoB(Fragment fragment) {
        if (m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f6433sNJMlCixm);
        }
        boolean zM6575JMlC = fragment.m6575JMlC();
        if (fragment.f6437YbLdHgwG && zM6575JMlC) {
            return;
        }
        this.f6553ixm.m6892lCixm(fragment);
        if (m6765EcrQTnpuWeUzy(fragment)) {
            this.f6537EcrQTnpuWeU = true;
        }
        fragment.f6425eUzyhK = true;
        m6746sNJMlCixm(fragment);
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public boolean m6760ZsNJMlCixm(ArrayList arrayList, ArrayList arrayList2, String str) {
        BackStackState backStackState = (BackStackState) this.f6531fZsNJMl.remove(str);
        if (backStackState == null) {
            return false;
        }
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            BackStackRecord backStackRecord = (BackStackRecord) obj;
            if (backStackRecord.f6315sNJMlCixm) {
                ArrayList arrayList3 = backStackRecord.f6673ixm;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    Fragment fragment = ((FragmentTransaction.Op) obj2).f6683EcrQTnpuWeUzy;
                    if (fragment != null) {
                        map.put(fragment.f6449jtfZsNJMlC, fragment);
                    }
                }
            }
        }
        Iterator it = backStackState.m6422zyhKqkFVOX(this, map).iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (((BackStackRecord) it.next()).mo6409zyhKqkFVOX(arrayList, arrayList2) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void m6761YbLdHgwG(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f6553ixm.m6910oBRSAaY(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f6567oBRSAaY;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                Fragment fragment = (Fragment) this.f6567oBRSAaY.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.f6530RSAaYb;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                BackStackRecord backStackRecord = (BackStackRecord) this.f6530RSAaYb.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(backStackRecord.toString());
                backStackRecord.m6413AaYbLdHgwGPDjtfZ(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f6535lCixm.get());
        synchronized (this.f6557zyhKqkFVOX) {
            try {
                int size3 = this.f6557zyhKqkFVOX.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i3 = 0; i3 < size3; i3++) {
                        OpGenerator opGenerator = (OpGenerator) this.f6557zyhKqkFVOX.get(i3);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i3);
                        printWriter.print(": ");
                        printWriter.println(opGenerator);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f6563xm);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f6545sNJMlCixm);
        if (this.f6561AaYbLdHgwGPDjtfZ != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f6561AaYbLdHgwGPDjtfZ);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f6542lCixm);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f6551Cixm);
        printWriter.print(" mStopped=");
        printWriter.print(this.f6540XoBRSAaYbLdHgw);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f6543eUzyhK);
        if (this.f6537EcrQTnpuWeU) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f6537EcrQTnpuWeU);
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public List m6762qkFVOXoB() {
        return this.f6553ixm.m6885DjtfZs();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean m6763YbLdHgw(MenuItem menuItem) {
        if (this.f6542lCixm < 1) {
            return false;
        }
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null && fragment.m6592VOXoBRSAa(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public FragmentStrictMode.Policy m6764EcrQTnpuWeUzyhK() {
        return this.f6550sNJMlCixm;
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final boolean m6765EcrQTnpuWeUzy(Fragment fragment) {
        return (fragment.f6431Cixm && fragment.f6443MlCixm) || fragment.f6448Cixm.m6790zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public boolean m6766npuWeUzy(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.m6481hKqkFVOXoB();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m6767YbLdHgwGPDjtfZsN(FragmentOnAttachListener fragmentOnAttachListener) {
        this.f6548RSAaYbLdHgwGP.add(fragmentOnAttachListener);
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public void m6768qkFVOXoBRSAaY(Fragment fragment) {
        if (m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.f6451tfZsNJMlCixm) {
            return;
        }
        fragment.f6451tfZsNJMlCixm = true;
        fragment.f6407hKqkFVOXoB = true ^ fragment.f6407hKqkFVOXoB;
        m6746sNJMlCixm(fragment);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final FragmentManagerViewModel m6769sNJMlC(Fragment fragment) {
        return this.f6568VOXoBRSAaYb.m6838YbLdHgwGPDjtfZsN(fragment);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m6770LdHgwGPDjtfZsNJM(Configuration configuration, boolean z) {
        if (z && (this.f6563xm instanceof OnConfigurationChangedProvider)) {
            m6803ZsNJMlCi(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null) {
                fragment.m6572sNJMlCi(configuration);
                if (z) {
                    fragment.f6448Cixm.m6770LdHgwGPDjtfZsNJM(configuration, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public void m6771Cixm(Fragment fragment) {
        if (fragment == null || (fragment.equals(m6727kFVOXoBRSAaY(fragment.f6449jtfZsNJMlC)) && (fragment.f6430YbLdHgwGPDjtfZsN == null || fragment.f6417zyhKq == this))) {
            Fragment fragment2 = this.f6570hKqkFVOX;
            this.f6570hKqkFVOX = fragment;
            m6705xb13f1487(fragment2);
            m6705xb13f1487(this.f6570hKqkFVOX);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public void m6772fZsNJMlCixm(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(m6727kFVOXoBRSAaY(fragment.f6449jtfZsNJMlC)) && (fragment.f6430YbLdHgwGPDjtfZsN == null || fragment.f6417zyhKq == this)) {
            fragment.f6453oBRSAaYb = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean m6773MlCixm(boolean z) {
        m6749Cixm(z);
        boolean z2 = false;
        while (m6755xm(this.f6555YbLdHgw, this.f6534OXoBRS)) {
            z2 = true;
            this.f6527EcrQTnpuWeUzy = true;
            try {
                m6709xb6ca75cb(this.f6555YbLdHgw, this.f6534OXoBRS);
                m6741DjtfZsNJMl();
            } catch (Throwable th) {
                m6741DjtfZsNJMl();
                throw th;
            }
        }
        m6718gwGPDjtfZsNJ();
        m6796tfZsNJMlCixm();
        this.f6553ixm.m6884EcrQTnpuWeUzy();
        return z2;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m6774ixm(int i) {
        try {
            this.f6527EcrQTnpuWeUzy = true;
            this.f6553ixm.m6886RSAaYb(i);
            m6688GPDjtfZsNJMl(i, false);
            Iterator it = m6739sNJMlCixm().iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).m6972fZsNJMl();
            }
            this.f6527EcrQTnpuWeUzy = false;
            m6773MlCixm(true);
        } catch (Throwable th) {
            this.f6527EcrQTnpuWeUzy = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m6775zyhKq(FragmentHostCallback fragmentHostCallback, FragmentContainer fragmentContainer, final Fragment fragment) {
        String str;
        if (this.f6563xm != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f6563xm = fragmentHostCallback;
        this.f6545sNJMlCixm = fragmentContainer;
        this.f6561AaYbLdHgwGPDjtfZ = fragment;
        if (fragment != null) {
            m6767YbLdHgwGPDjtfZsN(new FragmentOnAttachListener() { // from class: androidx.fragment.app.FragmentManager.7
                @Override // androidx.fragment.app.FragmentOnAttachListener
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public void mo6622EcrQTnpuWeUzy(FragmentManager fragmentManager, Fragment fragment2) {
                    fragment.m6476yhKqkFVOXoB(fragment2);
                }
            });
        } else if (fragmentHostCallback instanceof FragmentOnAttachListener) {
            m6767YbLdHgwGPDjtfZsN((FragmentOnAttachListener) fragmentHostCallback);
        }
        if (this.f6561AaYbLdHgwGPDjtfZ != null) {
            m6718gwGPDjtfZsNJ();
        }
        if (fragmentHostCallback instanceof OnBackPressedDispatcherOwner) {
            OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) fragmentHostCallback;
            OnBackPressedDispatcher onBackPressedDispatcherMo27ixm = onBackPressedDispatcherOwner.getOnBackPressedDispatcher();
            this.f6564qkFVOXoBRSAaY = onBackPressedDispatcherMo27ixm;
            LifecycleOwner lifecycleOwner = onBackPressedDispatcherOwner;
            if (fragment != null) {
                lifecycleOwner = fragment;
            }
            onBackPressedDispatcherMo27ixm.m85puWeUzyhK(lifecycleOwner, this.f6556puWeUzyhK);
        }
        if (fragment != null) {
            this.f6568VOXoBRSAaYb = fragment.f6417zyhKq.m6769sNJMlC(fragment);
        } else if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            this.f6568VOXoBRSAaYb = FragmentManagerViewModel.m6830DjtfZs(((ViewModelStoreOwner) fragmentHostCallback).mo14EcrQTnpuWeU());
        } else {
            this.f6568VOXoBRSAaYb = new FragmentManagerViewModel(false);
        }
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(m6747RSAaYbLdHgwGPDjt());
        this.f6553ixm.m6890VOXoBRSAa(this.f6568VOXoBRSAaYb);
        Object obj = this.f6563xm;
        if ((obj instanceof SavedStateRegistryOwner) && fragment == null) {
            SavedStateRegistry savedStateRegistryMo23DjtfZsNJMl = ((SavedStateRegistryOwner) obj).mo23DjtfZsNJMl();
            savedStateRegistryMo23DjtfZsNJMl.m14911puWeUzyhK("android:support:fragments", new SavedStateRegistry.SavedStateProvider() { // from class: com.dev47apps.obsdroidcam.㑲oデB㔆íᰛüឣÎᢆÔ㪒ý㲼RᜯS㱌AᒛÑ㻘a㭕ê㚓ã㾝æ㗙Y㒄ÐㅑbኞÓᬎL
                @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final Bundle mo309zyhKqkFVOX() {
                    return this.f22470zyhKqkFVOX.m6786oBRSAaYbLdHgwGPDj();
                }
            });
            Bundle bundleM14908EcrQTnpuWeUzy = savedStateRegistryMo23DjtfZsNJMl.m14908EcrQTnpuWeUzy("android:support:fragments");
            if (bundleM14908EcrQTnpuWeUzy != null) {
                m6798VOXoBRSAa(bundleM14908EcrQTnpuWeUzy);
            }
        }
        Object obj2 = this.f6563xm;
        if (obj2 instanceof ActivityResultRegistryOwner) {
            ActivityResultRegistry activityResultRegistryMo25qkFVOXoB = ((ActivityResultRegistryOwner) obj2).mo25qkFVOXoB();
            if (fragment != null) {
                str = fragment.f6449jtfZsNJMlC + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f6569jtfZsNJMlC = activityResultRegistryMo25qkFVOXoB.m133lCixm(str2 + "StartActivityForResult", new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.8
                @Override // androidx.p000activity.result.ActivityResultCallback
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public void mo125zyhKqkFVOX(ActivityResult activityResult) {
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f6544ZsNJMlCixm.pollFirst();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No Activities were started for result for " + this);
                        return;
                    }
                    String str3 = launchedFragmentInfo.f6588hKqkFVOX;
                    int i = launchedFragmentInfo.f6587EcrQTnpuWeUz;
                    Fragment fragmentM6889lCixm = FragmentManager.this.f6553ixm.m6889lCixm(str3);
                    if (fragmentM6889lCixm != null) {
                        fragmentM6889lCixm.mo6556sNJMlC(i, activityResult.m121EcrQTnpuWeUzy(), activityResult.m122zyhKqkFVOX());
                        return;
                    }
                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str3);
                }
            });
            this.f6541zyhKqkFVO = activityResultRegistryMo25qkFVOXoB.m133lCixm(str2 + "StartIntentSenderForResult", new FragmentIntentSenderContract(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.9
                @Override // androidx.p000activity.result.ActivityResultCallback
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public void mo125zyhKqkFVOX(ActivityResult activityResult) {
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f6544ZsNJMlCixm.pollFirst();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No IntentSenders were started for " + this);
                        return;
                    }
                    String str3 = launchedFragmentInfo.f6588hKqkFVOX;
                    int i = launchedFragmentInfo.f6587EcrQTnpuWeUz;
                    Fragment fragmentM6889lCixm = FragmentManager.this.f6553ixm.m6889lCixm(str3);
                    if (fragmentM6889lCixm != null) {
                        fragmentM6889lCixm.mo6556sNJMlC(i, activityResult.m121EcrQTnpuWeUzy(), activityResult.m122zyhKqkFVOX());
                        return;
                    }
                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                }
            });
            this.f6529lCixm = activityResultRegistryMo25qkFVOXoB.m133lCixm(str2 + "RequestPermissions", new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback<Map<String, Boolean>>() { // from class: androidx.fragment.app.FragmentManager.10
                @Override // androidx.p000activity.result.ActivityResultCallback
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public void mo125zyhKqkFVOX(Map map) {
                    int i;
                    String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                    ArrayList arrayList = new ArrayList(map.values());
                    int[] iArr = new int[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (((Boolean) arrayList.get(i2)).booleanValue()) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        iArr[i2] = i;
                    }
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.f6544ZsNJMlCixm.pollFirst();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No permissions were requested for " + this);
                        return;
                    }
                    String str3 = launchedFragmentInfo.f6588hKqkFVOX;
                    int i3 = launchedFragmentInfo.f6587EcrQTnpuWeUz;
                    Fragment fragmentM6889lCixm = FragmentManager.this.f6553ixm.m6889lCixm(str3);
                    if (fragmentM6889lCixm == null) {
                        Log.w("FragmentManager", wOsbJFEvz.QsZtERyQVJYC + str3);
                        return;
                    }
                    fragmentM6889lCixm.m6527XoBRSAaYbLdH(i3, strArr, iArr);
                }
            });
        }
        Object obj3 = this.f6563xm;
        if (obj3 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj3).mo35oBRSAaY(this.f6533EcrQTnpuWeU);
        }
        Object obj4 = this.f6563xm;
        if (obj4 instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj4).mo19lCixm(this.f6566zyhKqkFVOX);
        }
        Object obj5 = this.f6563xm;
        if (obj5 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj5).mo32zyhKq(this.f6565OXoBRSAaYbL);
        }
        Object obj6 = this.f6563xm;
        if (obj6 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj6).mo10DjtfZs(this.f6546DjtfZsNJMl);
        }
        Object obj7 = this.f6563xm;
        if ((obj7 instanceof MenuHost) && fragment == null) {
            ((MenuHost) obj7).mo33xm(this.f6552ixm);
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public FragmentLifecycleCallbacksDispatcher m6776Cixm() {
        return this.f6560zyhKq;
    }

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public void m6777vIEcr(FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        this.f6560zyhKq.m6662EcrQTnpuWeU(fragmentLifecycleCallbacks);
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public void m6778(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (this.f6569jtfZsNJMlC == null) {
            this.f6563xm.m6655EcrQTnpuWeUz(fragment, intent, i, bundle);
            return;
        }
        this.f6544ZsNJMlCixm.addLast(new LaunchedFragmentInfo(fragment.f6449jtfZsNJMlC, i));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f6569jtfZsNJMlC.m128zyhKqkFVOX(intent);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Set m6779AaYbLdHgwGPDjtfZ(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((BackStackRecord) arrayList.get(i)).f6673ixm;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                Fragment fragment = ((FragmentTransaction.Op) obj).f6683EcrQTnpuWeUzy;
                if (fragment != null && (viewGroup = fragment.f6440zyhK) != null) {
                    hashSet.add(SpecialEffectsController.m6968zyhKq(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public LayoutInflater.Factory2 m6780HgwGPDjtfZsNJMl() {
        return this.f6562jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public void m6781sNJMlCixm(FragmentStateManager fragmentStateManager) {
        Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
        if (fragmentM6875YbLdHgwGPDjtfZsN.f6405RSAaYbLdHg) {
            if (this.f6527EcrQTnpuWeUzy) {
                this.f6547OXoBRSAa = true;
            } else {
                fragmentM6875YbLdHgwGPDjtfZsN.f6405RSAaYbLdHg = false;
                fragmentStateManager.m6870qkFVOXoB();
            }
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m6782xm(String str) {
        this.f6558YbLdHgwGPDjtfZsN.remove(str);
        if (m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public boolean m6783sNJMlCi() {
        return m6698lCixm(null, -1, 0);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m6784OXoBRSAaYbL() {
        if (m6747RSAaYbLdHgwGPDjt()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final int m6785JMlC(String str, int i, boolean z) {
        ArrayList arrayList = this.f6530RSAaYb;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z) {
                return 0;
            }
            return this.f6530RSAaYb.size() - 1;
        }
        int size = this.f6530RSAaYb.size() - 1;
        while (size >= 0) {
            BackStackRecord backStackRecord = (BackStackRecord) this.f6530RSAaYb.get(size);
            if ((str != null && str.equals(backStackRecord.m6411LdHgwGPDjtfZsNJM())) || (i >= 0 && i == backStackRecord.f6317xm)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.f6530RSAaYb.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            BackStackRecord backStackRecord2 = (BackStackRecord) this.f6530RSAaYb.get(size - 1);
            if ((str == null || !str.equals(backStackRecord2.m6411LdHgwGPDjtfZsNJM())) && (i < 0 || i != backStackRecord2.f6317xm)) {
                break;
            }
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public Bundle m6786oBRSAaYbLdHgwGPDj() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        m6801oBRSAaYb();
        m6689vIEcrQTnpuWeU();
        m6773MlCixm(true);
        this.f6551Cixm = true;
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(true);
        ArrayList arrayListM6911hKqkFVOX = this.f6553ixm.m6911hKqkFVOX();
        ArrayList arrayListM6896qkFVOXoB = this.f6553ixm.m6896qkFVOXoB();
        if (!arrayListM6896qkFVOXoB.isEmpty()) {
            ArrayList arrayListM6899EcrQTnpuWeUz = this.f6553ixm.m6899EcrQTnpuWeUz();
            ArrayList arrayList = this.f6530RSAaYb;
            int i = 0;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i2 = 0; i2 < size; i2++) {
                    backStackRecordStateArr[i2] = new BackStackRecordState((BackStackRecord) this.f6530RSAaYb.get(i2));
                    if (m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f6530RSAaYb.get(i2));
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f6605hKqkFVOX = arrayListM6911hKqkFVOX;
            fragmentManagerState.f6602EcrQTnpuWeUz = arrayListM6899EcrQTnpuWeUz;
            fragmentManagerState.f6599VOXoBRSAa = backStackRecordStateArr;
            fragmentManagerState.f6600RSAaY = this.f6535lCixm.get();
            Fragment fragment = this.f6570hKqkFVOX;
            if (fragment != null) {
                fragmentManagerState.f6603LdHgwGPDjtfZsNJM = fragment.f6449jtfZsNJMlC;
            }
            fragmentManagerState.f6604jtfZsNJMlC.addAll(this.f6531fZsNJMl.keySet());
            fragmentManagerState.f6601zyhKqkFVO.addAll(this.f6531fZsNJMl.values());
            fragmentManagerState.f6598lCixm = new ArrayList(this.f6544ZsNJMlCixm);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.f6558YbLdHgwGPDjtfZsN.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f6558YbLdHgwGPDjtfZsN.get(str));
            }
            int size2 = arrayListM6896qkFVOXoB.size();
            while (i < size2) {
                Object obj = arrayListM6896qkFVOXoB.get(i);
                i++;
                FragmentState fragmentState = (FragmentState) obj;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", fragmentState);
                bundle.putBundle("fragment_" + fragmentState.f6628EcrQTnpuWeUz, bundle2);
            }
        } else if (m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public FragmentFactory m6787Cixm() {
        FragmentFactory fragmentFactory = this.f6554EcrQTnpuWeUz;
        if (fragmentFactory != null) {
            return fragmentFactory;
        }
        Fragment fragment = this.f6561AaYbLdHgwGPDjtfZ;
        return fragment != null ? fragment.f6417zyhKq.m6787Cixm() : this.f6538VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public void m6788DjtfZsNJ(int i, int i2, boolean z) {
        if (i >= 0) {
            m6702(new PopBackStackState(null, i, i2), z);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public List m6789bLdHgwGPDjtfZs() {
        return this.f6553ixm.m6895RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean m6790zyhKqkFVOX() {
        boolean zM6765EcrQTnpuWeUzy = false;
        for (Fragment fragment : this.f6553ixm.m6885DjtfZs()) {
            if (fragment != null) {
                zM6765EcrQTnpuWeUzy = m6765EcrQTnpuWeUzy(fragment);
            }
            if (zM6765EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void m6791VOXoBRSAaYb() {
        m6774ixm(5);
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public void m6792bLdHgwGPDjt(Fragment fragment) {
        this.f6568VOXoBRSAaYb.m6833EcrQTnpuWeU(fragment);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m6793Cixm() {
        this.f6551Cixm = false;
        this.f6540XoBRSAaYbLdHgw = false;
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(false);
        m6774ixm(7);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean m6794jtfZsNJMlC(MenuItem menuItem) {
        if (this.f6542lCixm < 1) {
            return false;
        }
        for (Fragment fragment : this.f6553ixm.m6895RSAaYbLdHgwGP()) {
            if (fragment != null && fragment.m6597OXoBRSAaYbLdHg(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m6795Cixm() {
        this.f6540XoBRSAaYbLdHgw = true;
        this.f6568VOXoBRSAaYb.m6843zyhKqkFVOX(true);
        m6774ixm(4);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m6796tfZsNJMlCixm() {
        if (this.f6547OXoBRSAa) {
            this.f6547OXoBRSAa = false;
            m6695RSAaYbLdHg();
        }
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public void m6797hKqkFVOX(Fragment fragment, boolean z) {
        ViewGroup viewGroupM6692yhKqkFVOXoB = m6692yhKqkFVOXoB(fragment);
        if (viewGroupM6692yhKqkFVOXoB == null || !(viewGroupM6692yhKqkFVOXoB instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM6692yhKqkFVOXoB).setDrawDisappearingViewsLast(!z);
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public void m6798VOXoBRSAa(Parcelable parcelable) {
        FragmentStateManager fragmentStateManager;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f6563xm.m6654RSAaYbLdHgwGP().getClassLoader());
                this.f6558YbLdHgwGPDjtfZsN.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f6563xm.m6654RSAaYbLdHgwGP().getClassLoader());
                arrayList.add((FragmentState) bundle.getParcelable("state"));
            }
        }
        this.f6553ixm.m6904AaYbLdHgwGPDjtfZ(arrayList);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.f6553ixm.m6906xm();
        ArrayList arrayList2 = fragmentManagerState.f6605hKqkFVOX;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            FragmentState fragmentStateM6891RSAaY = this.f6553ixm.m6891RSAaY((String) obj, null);
            if (fragmentStateM6891RSAaY != null) {
                Fragment fragmentM6832fZsNJMl = this.f6568VOXoBRSAaYb.m6832fZsNJMl(fragmentStateM6891RSAaY.f6628EcrQTnpuWeUz);
                if (fragmentM6832fZsNJMl != null) {
                    if (m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentM6832fZsNJMl);
                    }
                    fragmentStateManager = new FragmentStateManager(this.f6560zyhKq, this.f6553ixm, fragmentM6832fZsNJMl, fragmentStateM6891RSAaY);
                } else {
                    fragmentStateManager = new FragmentStateManager(this.f6560zyhKq, this.f6553ixm, this.f6563xm.m6654RSAaYbLdHgwGP().getClassLoader(), m6787Cixm(), fragmentStateM6891RSAaY);
                }
                Fragment fragmentM6875YbLdHgwGPDjtfZsN = fragmentStateManager.m6875YbLdHgwGPDjtfZsN();
                fragmentM6875YbLdHgwGPDjtfZsN.f6417zyhKq = this;
                if (m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentM6875YbLdHgwGPDjtfZsN.f6449jtfZsNJMlC + "): " + fragmentM6875YbLdHgwGPDjtfZsN);
                }
                fragmentStateManager.m6869RSAaYbLdHgwGP(this.f6563xm.m6654RSAaYbLdHgwGP().getClassLoader());
                this.f6553ixm.m6908OXoBRSAaYbL(fragmentStateManager);
                fragmentStateManager.m6866lCixm(this.f6542lCixm);
            }
        }
        for (Fragment fragment : this.f6568VOXoBRSAaYb.m6836qkFVOXoB()) {
            if (!this.f6553ixm.m6898ixm(fragment.f6449jtfZsNJMlC)) {
                if (m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f6605hKqkFVOX);
                }
                this.f6568VOXoBRSAaYb.m6833EcrQTnpuWeU(fragment);
                fragment.f6417zyhKq = this;
                FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.f6560zyhKq, this.f6553ixm, fragment);
                fragmentStateManager2.m6866lCixm(1);
                fragmentStateManager2.m6870qkFVOXoB();
                fragment.f6425eUzyhK = true;
                fragmentStateManager2.m6870qkFVOXoB();
            }
        }
        this.f6553ixm.m6893sNJMlCixm(fragmentManagerState.f6602EcrQTnpuWeUz);
        if (fragmentManagerState.f6599VOXoBRSAa != null) {
            this.f6530RSAaYb = new ArrayList(fragmentManagerState.f6599VOXoBRSAa.length);
            int i2 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f6599VOXoBRSAa;
                if (i2 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecord backStackRecordM6417EcrQTnpuWeUzy = backStackRecordStateArr[i2].m6417EcrQTnpuWeUzy(this);
                if (m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i2 + " (index " + backStackRecordM6417EcrQTnpuWeUzy.f6317xm + "): " + backStackRecordM6417EcrQTnpuWeUzy);
                    PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                    backStackRecordM6417EcrQTnpuWeUzy.m6416hKqkFVOX("  ", printWriter, false);
                    printWriter.close();
                }
                this.f6530RSAaYb.add(backStackRecordM6417EcrQTnpuWeUzy);
                i2++;
            }
        } else {
            this.f6530RSAaYb = null;
        }
        this.f6535lCixm.set(fragmentManagerState.f6600RSAaY);
        String str3 = fragmentManagerState.f6603LdHgwGPDjtfZsNJM;
        if (str3 != null) {
            Fragment fragmentM6727kFVOXoBRSAaY = m6727kFVOXoBRSAaY(str3);
            this.f6570hKqkFVOX = fragmentM6727kFVOXoBRSAaY;
            m6705xb13f1487(fragmentM6727kFVOXoBRSAaY);
        }
        ArrayList arrayList3 = fragmentManagerState.f6604jtfZsNJMlC;
        if (arrayList3 != null) {
            for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                this.f6531fZsNJMl.put((String) arrayList3.get(i3), (BackStackState) fragmentManagerState.f6601zyhKqkFVO.get(i3));
            }
        }
        this.f6544ZsNJMlCixm = new ArrayDeque(fragmentManagerState.f6598lCixm);
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public boolean m6799OXoBRSAaYbLdHg(int i, int i2) {
        if (i >= 0) {
            return m6698lCixm(null, i, i2);
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public Fragment m6800oBRSAaYbLdHgwGPD(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentM6727kFVOXoBRSAaY = m6727kFVOXoBRSAaY(string);
        if (fragmentM6727kFVOXoBRSAaY == null) {
            m6803ZsNJMlCi(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentM6727kFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m6801oBRSAaYb() {
        Iterator it = m6739sNJMlCixm().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).m6979YbLdHgwGPDjtfZsN();
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public Fragment m6802jtfZsNJMl(String str) {
        return this.f6553ixm.m6889lCixm(str);
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final void m6803ZsNJMlCi(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
        FragmentHostCallback fragmentHostCallback = this.f6563xm;
        if (fragmentHostCallback != null) {
            try {
                fragmentHostCallback.mo6625ixm("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw runtimeException;
            }
        }
        try {
            m6761YbLdHgwG("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public FragmentStateManager m6804hKqkFVOX(Fragment fragment) {
        FragmentStateManager fragmentStateManagerM6903zyhKq = this.f6553ixm.m6903zyhKq(fragment.f6449jtfZsNJMlC);
        if (fragmentStateManagerM6903zyhKq != null) {
            return fragmentStateManagerM6903zyhKq;
        }
        FragmentStateManager fragmentStateManager = new FragmentStateManager(this.f6560zyhKq, this.f6553ixm, fragment);
        fragmentStateManager.m6869RSAaYbLdHgwGP(this.f6563xm.m6654RSAaYbLdHgwGP().getClassLoader());
        fragmentStateManager.m6866lCixm(this.f6542lCixm);
        return fragmentStateManager;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m6749Cixm(boolean z) {
        if (this.f6527EcrQTnpuWeUzy) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f6563xm == null) {
            if (!this.f6543eUzyhK) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f6563xm.m6657zyhKqkFVOX().getLooper()) {
            throw new IllegalStateException(Rmgpdv.lrN);
        }
        if (!z) {
            m6784OXoBRSAaYbL();
        }
        if (this.f6555YbLdHgw == null) {
            this.f6555YbLdHgw = new ArrayList();
            this.f6534OXoBRS = new ArrayList();
        }
    }

    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new Parcelable.Creator<LaunchedFragmentInfo>() { // from class: androidx.fragment.app.FragmentManager.LaunchedFragmentInfo.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }
        };

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f6587EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public String f6588hKqkFVOX;

        public LaunchedFragmentInfo(String str, int i) {
            this.f6588hKqkFVOX = str;
            this.f6587EcrQTnpuWeUz = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f6588hKqkFVOX);
            parcel.writeInt(this.f6587EcrQTnpuWeUz);
        }

        public LaunchedFragmentInfo(Parcel parcel) {
            this.f6588hKqkFVOX = parcel.readString();
            this.f6587EcrQTnpuWeUz = parcel.readInt();
        }
    }
}
