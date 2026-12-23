package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class Transition implements Cloneable {

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public long f14941RSAaYbLdHg;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public ArrayList f14947zyhKq;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public SeekController f14954kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public EpicenterCallback f14956SAaYbLdH;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public ArrayList f14960YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public ArrayMap f14967zyhK;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public TransitionPropagation f14969MlCixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public long f14971JMlC;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public TransitionListener[] f14973Cixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static final Animator[] f14937EcrQTnpuW = new Animator[0];

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public static final int[] f14936hKqkFVOXoB = {2, 1, 3, 4};

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static final PathMotion f14939jtfZsNJMl = new PathMotion() { // from class: androidx.transition.Transition.1
        @Override // androidx.transition.PathMotion
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Path mo14966zyhKqkFVOX(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static ThreadLocal f14938x30d4d93a = new ThreadLocal();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public String f14977hKqkFVOX = getClass().getName();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f14964EcrQTnpuWeUz = -1;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f14949VOXoBRSAa = -1;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public TimeInterpolator f14951RSAaY = null;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public ArrayList f14968LdHgwGPDjtfZsNJM = new ArrayList();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public ArrayList f14974jtfZsNJMlC = new ArrayList();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ArrayList f14953zyhKqkFVO = null;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public ArrayList f14942lCixm = null;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ArrayList f14957ZsNJMlCixm = null;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ArrayList f14948EcrQTnpuWeU = null;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public ArrayList f14963Cixm = null;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public ArrayList f14952XoBRSAaYbLdHgw = null;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public ArrayList f14955eUzyhK = null;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public ArrayList f14959OXoBRSAa = null;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public ArrayList f14966YbLdHgw = null;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public TransitionValuesMaps f14946OXoBRS = new TransitionValuesMaps();

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public TransitionValuesMaps f14944xb13f1487 = new TransitionValuesMaps();

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public TransitionSet f14972VOXoBRSAaYb = null;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int[] f14962sNJMlCixm = f14936hKqkFVOXoB;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f14958x6428a58a = false;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public ArrayList f14970ixm = new ArrayList();

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public Animator[] f14975Cixm = f14937EcrQTnpuW;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public int f14950LdHgwGPDjtfZ = 0;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean f14976tfZsNJMlCixm = false;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f14965YbLdHgwG = false;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public Transition f14940vIEcrQTnpuWeU = null;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public ArrayList f14943 = null;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public ArrayList f14961Cixm = new ArrayList();

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public PathMotion f14945Cixm = f14939jtfZsNJMl;

    public static class AnimationInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public String f14981EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public WindowId f14982RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public TransitionValues f14983ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public View f14984zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Animator f14985jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Transition f14986oBRSAaY;

        public AnimationInfo(View view, String str, Transition transition, WindowId windowId, TransitionValues transitionValues, Animator animator) {
            this.f14984zyhKqkFVOX = view;
            this.f14981EcrQTnpuWeUzy = str;
            this.f14983ixm = transitionValues;
            this.f14982RSAaYb = windowId;
            this.f14986oBRSAaY = transition;
            this.f14985jtfZsNJMlC = animator;
        }
    }

    public static class ArrayListManager {
        private ArrayListManager() {
        }
    }

    public static abstract class EpicenterCallback {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public abstract Rect mo15041zyhKqkFVOX(Transition transition);
    }

    public static class Impl26 {
        private Impl26() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m15144EcrQTnpuWeUzy(Animator animator, long j) {
            ((AnimatorSet) animator).setCurrentPlayTime(j);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static long m15145zyhKqkFVOX(Animator animator) {
            return animator.getTotalDuration();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MatchOrder {
    }

    public class SeekController extends TransitionListenerAdapter implements TransitionSeekController, DynamicAnimation.OnAnimationUpdateListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ArrayList f14987EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f14988RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ArrayList f14989ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f14990zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Consumer[] f14991jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ Transition f14992qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f14993oBRSAaY;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m15146DjtfZs() {
            this.f14988RSAaYb = true;
            ArrayList arrayList = this.f14987EcrQTnpuWeUzy;
            if (arrayList != null) {
                this.f14987EcrQTnpuWeUzy = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((Consumer) arrayList.get(i)).accept(this);
                }
            }
            m15148lCixm();
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public long m15147fZsNJMl() {
            return this.f14992qkFVOXoBRSAaY.m15110eUzyhK();
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m15148lCixm() {
            ArrayList arrayList = this.f14989ixm;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.f14989ixm.size();
            if (this.f14991jtfZsNJMlC == null) {
                this.f14991jtfZsNJMlC = new Consumer[size];
            }
            Consumer[] consumerArr = (Consumer[]) this.f14989ixm.toArray(this.f14991jtfZsNJMlC);
            this.f14991jtfZsNJMlC = null;
            for (int i = 0; i < size; i++) {
                consumerArr[i].accept(this);
                consumerArr[i] = null;
            }
            this.f14991jtfZsNJMlC = consumerArr;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m15149YbLdHgwGPDjtfZsN() {
            long j = m15147fZsNJMl() == 0 ? 1L : 0L;
            this.f14992qkFVOXoBRSAaY.mo15092RSAaYbLdHg(j, this.f14990zyhKqkFVOX);
            this.f14990zyhKqkFVOX = j;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo14991jtfZsNJMlC(Transition transition) {
            this.f14993oBRSAaY = true;
        }

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo6025oBRSAaY(DynamicAnimation dynamicAnimation, float f, float f2) {
            long jMax = Math.max(-1L, Math.min(m15147fZsNJMl() + 1, Math.round(f)));
            this.f14992qkFVOXoBRSAaY.mo15092RSAaYbLdHg(jMax, this.f14990zyhKqkFVOX);
            this.f14990zyhKqkFVOX = jMax;
            m15148lCixm();
        }
    }

    public interface TransitionListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo14986EcrQTnpuWeUzy(Transition transition);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo14987RSAaYb(Transition transition);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo14988ixm(Transition transition, boolean z);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        void mo14989puWeUzyhK(Transition transition);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo14990zyhKqkFVOX(Transition transition);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        void mo14991jtfZsNJMlC(Transition transition);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        void mo14992qkFVOXoBRSAaY(Transition transition, boolean z);
    }

    public interface TransitionNotification {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final TransitionNotification f14997zyhKqkFVOX = new TransitionNotification() { // from class: androidx.transition.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo15150zyhKqkFVOX(Transition.TransitionListener transitionListener, Transition transition, boolean z) {
                transitionListener.mo14992qkFVOXoBRSAaY(transition, z);
            }
        };

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final TransitionNotification f14994EcrQTnpuWeUzy = new TransitionNotification() { // from class: androidx.transition.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo15150zyhKqkFVOX(Transition.TransitionListener transitionListener, Transition transition, boolean z) {
                transitionListener.mo14988ixm(transition, z);
            }
        };

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final TransitionNotification f14996ixm = new TransitionNotification() { // from class: androidx.transition.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo15150zyhKqkFVOX(Transition.TransitionListener transitionListener, Transition transition, boolean z) {
                transitionListener.mo14991jtfZsNJMlC(transition);
            }
        };

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final TransitionNotification f14995RSAaYb = new TransitionNotification() { // from class: androidx.transition.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo15150zyhKqkFVOX(Transition.TransitionListener transitionListener, Transition transition, boolean z) {
                transitionListener.mo14986EcrQTnpuWeUzy(transition);
            }
        };

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final TransitionNotification f14998oBRSAaY = new TransitionNotification() { // from class: androidx.transition.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
            @Override // androidx.transition.Transition.TransitionNotification
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo15150zyhKqkFVOX(Transition.TransitionListener transitionListener, Transition transition, boolean z) {
                transitionListener.mo14989puWeUzyhK(transition);
            }
        };

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo15150zyhKqkFVOX(TransitionListener transitionListener, Transition transition, boolean z);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m15087RSAaYb(TransitionValuesMaps transitionValuesMaps, View view, TransitionValues transitionValues) {
        transitionValuesMaps.f15029zyhKqkFVOX.put(view, transitionValues);
        int id = view.getId();
        if (id >= 0) {
            if (transitionValuesMaps.f15026EcrQTnpuWeUzy.indexOfKey(id) >= 0) {
                transitionValuesMaps.f15026EcrQTnpuWeUzy.put(id, null);
            } else {
                transitionValuesMaps.f15026EcrQTnpuWeUzy.put(id, view);
            }
        }
        String strM4959ZsNJMlCixm = ViewCompat.m4959ZsNJMlCixm(view);
        if (strM4959ZsNJMlCixm != null) {
            if (transitionValuesMaps.f15027RSAaYb.containsKey(strM4959ZsNJMlCixm)) {
                transitionValuesMaps.f15027RSAaYb.put(strM4959ZsNJMlCixm, null);
            } else {
                transitionValuesMaps.f15027RSAaYb.put(strM4959ZsNJMlCixm, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (transitionValuesMaps.f15028ixm.m2017puWeUzyhK(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    transitionValuesMaps.f15028ixm.m2015qkFVOXoB(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) transitionValuesMaps.f15028ixm.m2020jtfZsNJMlC(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    transitionValuesMaps.f15028ixm.m2015qkFVOXoB(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static boolean m15088zyhKq(TransitionValues transitionValues, TransitionValues transitionValues2, String str) {
        Object obj = transitionValues.f15025zyhKqkFVOX.get(str);
        Object obj2 = transitionValues2.f15025zyhKqkFVOX.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static ArrayMap m15089jtfZsNJMlC() {
        ArrayMap arrayMap = (ArrayMap) f14938x30d4d93a.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        ArrayMap arrayMap2 = new ArrayMap();
        f14938x30d4d93a.set(arrayMap2);
        return arrayMap2;
    }

    public void cancel() {
        int size = this.f14970ixm.size();
        Animator[] animatorArr = (Animator[]) this.f14970ixm.toArray(this.f14975Cixm);
        this.f14975Cixm = f14937EcrQTnpuW;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.f14975Cixm = animatorArr;
        m15140tfZsNJMlCixm(TransitionNotification.f14996ixm, false);
    }

    public String toString() {
        return mo15141oBRSAaYb("");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Transition mo15090EcrQTnpuWeUzy(View view) {
        this.f14974jtfZsNJMlC.add(view);
        return this;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public void m15091vIEcrQTnpuWeU(ViewGroup viewGroup) {
        AnimationInfo animationInfo;
        this.f14947zyhKq = new ArrayList();
        this.f14960YbLdHgwGPDjtfZsN = new ArrayList();
        m15139Cixm(this.f14946OXoBRS, this.f14944xb13f1487);
        ArrayMap arrayMapM15089jtfZsNJMlC = m15089jtfZsNJMlC();
        int size = arrayMapM15089jtfZsNJMlC.getSize();
        WindowId windowId = viewGroup.getWindowId();
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = (Animator) arrayMapM15089jtfZsNJMlC.m2209jtfZsNJMlC(i);
            if (animator != null && (animationInfo = (AnimationInfo) arrayMapM15089jtfZsNJMlC.get(animator)) != null && animationInfo.f14984zyhKqkFVOX != null && windowId.equals(animationInfo.f14982RSAaYb)) {
                TransitionValues transitionValues = animationInfo.f14983ixm;
                View view = animationInfo.f14984zyhKqkFVOX;
                TransitionValues transitionValuesM15100OXoBRS = m15100OXoBRS(view, true);
                TransitionValues transitionValuesM15112sNJMlCixm = m15112sNJMlCixm(view, true);
                if (transitionValuesM15100OXoBRS == null && transitionValuesM15112sNJMlCixm == null) {
                    transitionValuesM15112sNJMlCixm = (TransitionValues) this.f14944xb13f1487.f15029zyhKqkFVOX.get(view);
                }
                if ((transitionValuesM15100OXoBRS != null || transitionValuesM15112sNJMlCixm != null) && animationInfo.f14986oBRSAaY.mo15137VOXoBRSAaYb(transitionValues, transitionValuesM15112sNJMlCixm)) {
                    Transition transition = animationInfo.f14986oBRSAaY;
                    if (transition.m15127LdHgwGPDjtfZsNJM().f14954kFVOXoBRSAaY != null) {
                        animator.cancel();
                        transition.f14970ixm.remove(animator);
                        arrayMapM15089jtfZsNJMlC.remove(animator);
                        if (transition.f14970ixm.size() == 0) {
                            transition.m15140tfZsNJMlCixm(TransitionNotification.f14996ixm, false);
                            if (!transition.f14965YbLdHgwG) {
                                transition.f14965YbLdHgwG = true;
                                transition.m15140tfZsNJMlCixm(TransitionNotification.f14994EcrQTnpuWeUzy, false);
                            }
                        }
                    } else if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        arrayMapM15089jtfZsNJMlC.remove(animator);
                    }
                }
            }
        }
        mo15136zyhKqkFVOX(viewGroup, this.f14946OXoBRS, this.f14944xb13f1487, this.f14947zyhKq, this.f14960YbLdHgwGPDjtfZsN);
        if (this.f14954kFVOXoBRSAaY == null) {
            mo15099Cixm();
        } else if (Build.VERSION.SDK_INT >= 34) {
            mo15096();
            this.f14954kFVOXoBRSAaY.m15149YbLdHgwGPDjtfZsN();
            this.f14954kFVOXoBRSAaY.m15146DjtfZs();
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public void mo15092RSAaYbLdHg(long j, long j2) {
        long jM15110eUzyhK = m15110eUzyhK();
        int i = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > jM15110eUzyhK && j <= jM15110eUzyhK)) {
            this.f14965YbLdHgwG = false;
            m15140tfZsNJMlCixm(TransitionNotification.f14997zyhKqkFVOX, z);
        }
        int size = this.f14970ixm.size();
        Animator[] animatorArr = (Animator[]) this.f14970ixm.toArray(this.f14975Cixm);
        this.f14975Cixm = f14937EcrQTnpuW;
        while (i < size) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            Impl26.m15144EcrQTnpuWeUzy(animator, Math.min(Math.max(0L, j), Impl26.m15145zyhKqkFVOX(animator)));
            i++;
            jM15110eUzyhK = jM15110eUzyhK;
        }
        long j3 = jM15110eUzyhK;
        this.f14975Cixm = animatorArr;
        if ((j <= j3 || j2 > j3) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j3) {
            this.f14965YbLdHgwG = true;
        }
        m15140tfZsNJMlCixm(TransitionNotification.f14994EcrQTnpuWeUzy, z);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public abstract void mo14971DjtfZs(TransitionValues transitionValues);

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public void mo15093hKqkFVOXoB(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f14945Cixm = f14939jtfZsNJMl;
        } else {
            this.f14945Cixm = pathMotion;
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public List m15094lCixm() {
        return this.f14968LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public Transition mo15095EcrQTnpuW(TimeInterpolator timeInterpolator) {
        this.f14951RSAaY = timeInterpolator;
        return this;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public void mo15096() {
        ArrayMap arrayMapM15089jtfZsNJMlC = m15089jtfZsNJMlC();
        this.f14941RSAaYbLdHg = 0L;
        for (int i = 0; i < this.f14961Cixm.size(); i++) {
            Animator animator = (Animator) this.f14961Cixm.get(i);
            AnimationInfo animationInfo = (AnimationInfo) arrayMapM15089jtfZsNJMlC.get(animator);
            if (animator != null && animationInfo != null) {
                if (m15113DjtfZsNJMl() >= 0) {
                    animationInfo.f14985jtfZsNJMlC.setDuration(m15113DjtfZsNJMl());
                }
                if (m15107zyhKqkFVO() >= 0) {
                    animationInfo.f14985jtfZsNJMlC.setStartDelay(m15107zyhKqkFVO() + animationInfo.f14985jtfZsNJMlC.getStartDelay());
                }
                if (m15133xm() != null) {
                    animationInfo.f14985jtfZsNJMlC.setInterpolator(m15133xm());
                }
                this.f14970ixm.add(animator);
                this.f14941RSAaYbLdHg = Math.max(this.f14941RSAaYbLdHg, Impl26.m15145zyhKqkFVOX(animator));
            }
        }
        this.f14961Cixm.clear();
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public Transition mo15097x30d4d93a(long j) {
        this.f14964EcrQTnpuWeUz = j;
        return this;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean mo15098xb13f1487() {
        return !this.f14970ixm.isEmpty();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public Animator mo14972EcrQTnpuWeU(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public void mo15099Cixm() {
        m15102AaYbLdH();
        ArrayMap arrayMapM15089jtfZsNJMlC = m15089jtfZsNJMlC();
        ArrayList arrayList = this.f14961Cixm;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (arrayMapM15089jtfZsNJMlC.containsKey(animator)) {
                m15102AaYbLdH();
                m15126zyhK(animator, arrayMapM15089jtfZsNJMlC);
            }
        }
        this.f14961Cixm.clear();
        m15134OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public TransitionValues m15100OXoBRS(View view, boolean z) {
        TransitionSet transitionSet = this.f14972VOXoBRSAaYb;
        if (transitionSet != null) {
            return transitionSet.m15100OXoBRS(view, z);
        }
        return (TransitionValues) (z ? this.f14946OXoBRS : this.f14944xb13f1487).f15029zyhKqkFVOX.get(view);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void mo15101lCixm(TransitionValues transitionValues) {
        String[] strArrMo15156EcrQTnpuWeUzy;
        if (this.f14969MlCixm == null || transitionValues.f15025zyhKqkFVOX.isEmpty() || (strArrMo15156EcrQTnpuWeUzy = this.f14969MlCixm.mo15156EcrQTnpuWeUzy()) == null) {
            return;
        }
        for (String str : strArrMo15156EcrQTnpuWeUzy) {
            if (!transitionValues.f15025zyhKqkFVOX.containsKey(str)) {
                this.f14969MlCixm.mo15157zyhKqkFVOX(transitionValues);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public void m15102AaYbLdH() {
        if (this.f14950LdHgwGPDjtfZ == 0) {
            m15140tfZsNJMlCixm(TransitionNotification.f14997zyhKqkFVOX, false);
            this.f14965YbLdHgwG = false;
        }
        this.f14950LdHgwGPDjtfZ++;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public List m15103EcrQTnpuWeU() {
        return this.f14953zyhKqkFVO;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public TransitionPropagation m15104VOXoBRSAa() {
        return this.f14969MlCixm;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m15105LdHgwGPDjtfZ(Transition transition, TransitionNotification transitionNotification, boolean z) {
        Transition transition2 = this.f14940vIEcrQTnpuWeU;
        if (transition2 != null) {
            transition2.m15105LdHgwGPDjtfZ(transition, transitionNotification, z);
        }
        ArrayList arrayList = this.f14943;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f14943.size();
        TransitionListener[] transitionListenerArr = this.f14973Cixm;
        if (transitionListenerArr == null) {
            transitionListenerArr = new TransitionListener[size];
        }
        this.f14973Cixm = null;
        TransitionListener[] transitionListenerArr2 = (TransitionListener[]) this.f14943.toArray(transitionListenerArr);
        for (int i = 0; i < size; i++) {
            transitionNotification.mo15150zyhKqkFVOX(transitionListenerArr2[i], transition, z);
            transitionListenerArr2[i] = null;
        }
        this.f14973Cixm = transitionListenerArr2;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public List m15106XoBRSAaYbLdHgw() {
        return this.f14974jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public long m15107zyhKqkFVO() {
        return this.f14964EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public Transition mo15108kFVOXoBRSAaY(long j) {
        this.f14949VOXoBRSAa = j;
        return this;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public EpicenterCallback m15109lCixm() {
        return this.f14956SAaYbLdH;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final long m15110eUzyhK() {
        return this.f14941RSAaYbLdHg;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public void mo15111SAaYbLdH(View view) {
        if (this.f14976tfZsNJMlCixm) {
            if (!this.f14965YbLdHgwG) {
                int size = this.f14970ixm.size();
                Animator[] animatorArr = (Animator[]) this.f14970ixm.toArray(this.f14975Cixm);
                this.f14975Cixm = f14937EcrQTnpuW;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.f14975Cixm = animatorArr;
                m15140tfZsNJMlCixm(TransitionNotification.f14998oBRSAaY, false);
            }
            this.f14976tfZsNJMlCixm = false;
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public TransitionValues m15112sNJMlCixm(View view, boolean z) {
        TransitionSet transitionSet = this.f14972VOXoBRSAaYb;
        if (transitionSet != null) {
            return transitionSet.m15112sNJMlCixm(view, z);
        }
        ArrayList arrayList = z ? this.f14947zyhKq : this.f14960YbLdHgwGPDjtfZsN;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            TransitionValues transitionValues = (TransitionValues) arrayList.get(i);
            if (transitionValues == null) {
                return null;
            }
            if (transitionValues.f15023EcrQTnpuWeUzy == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (TransitionValues) (z ? this.f14960YbLdHgwGPDjtfZsN : this.f14947zyhKq).get(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long m15113DjtfZsNJMl() {
        return this.f14949VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m15114x6428a58a(ArrayMap arrayMap, ArrayMap arrayMap2, LongSparseArray longSparseArray, LongSparseArray longSparseArray2) {
        View view;
        int iM2012EcrQTnpuWeU = longSparseArray.m2012EcrQTnpuWeU();
        for (int i = 0; i < iM2012EcrQTnpuWeU; i++) {
            View view2 = (View) longSparseArray.m2022zyhKqkFVOX(i);
            if (view2 != null && m15119sNJMlCixm(view2) && (view = (View) longSparseArray2.m2020jtfZsNJMlC(longSparseArray.m2010DjtfZs(i))) != null && m15119sNJMlCixm(view)) {
                TransitionValues transitionValues = (TransitionValues) arrayMap.get(view2);
                TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view);
                if (transitionValues != null && transitionValues2 != null) {
                    this.f14947zyhKq.add(transitionValues);
                    this.f14960YbLdHgwGPDjtfZsN.add(transitionValues2);
                    arrayMap.remove(view2);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m15115YbLdHgwGPDjtfZsN(ArrayMap arrayMap, ArrayMap arrayMap2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) sparseArray.valueAt(i);
            if (view2 != null && m15119sNJMlCixm(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i))) != null && m15119sNJMlCixm(view)) {
                TransitionValues transitionValues = (TransitionValues) arrayMap.get(view2);
                TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view);
                if (transitionValues != null && transitionValues2 != null) {
                    this.f14947zyhKq.add(transitionValues);
                    this.f14960YbLdHgwGPDjtfZsN.add(transitionValues2);
                    arrayMap.remove(view2);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    @Override // 
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f14961Cixm = new ArrayList();
            transition.f14946OXoBRS = new TransitionValuesMaps();
            transition.f14944xb13f1487 = new TransitionValuesMaps();
            transition.f14947zyhKq = null;
            transition.f14960YbLdHgwGPDjtfZsN = null;
            transition.f14954kFVOXoBRSAaY = null;
            transition.f14940vIEcrQTnpuWeU = this;
            transition.f14943 = null;
            return transition;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public Transition mo15117Cixm(TransitionListener transitionListener) {
        Transition transition;
        ArrayList arrayList = this.f14943;
        if (arrayList != null) {
            if (!arrayList.remove(transitionListener) && (transition = this.f14940vIEcrQTnpuWeU) != null) {
                transition.mo15117Cixm(transitionListener);
            }
            if (this.f14943.size() == 0) {
                this.f14943 = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m15118qkFVOXoB(ViewGroup viewGroup, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayMap arrayMap;
        m15130zyhKq(z);
        if ((this.f14968LdHgwGPDjtfZsNJM.size() > 0 || this.f14974jtfZsNJMlC.size() > 0) && (((arrayList = this.f14953zyhKqkFVO) == null || arrayList.isEmpty()) && ((arrayList2 = this.f14942lCixm) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f14968LdHgwGPDjtfZsNJM.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f14968LdHgwGPDjtfZsNJM.get(i)).intValue());
                if (viewFindViewById != null) {
                    TransitionValues transitionValues = new TransitionValues(viewFindViewById);
                    if (z) {
                        mo14971DjtfZs(transitionValues);
                    } else {
                        mo14975qkFVOXoBRSAaY(transitionValues);
                    }
                    transitionValues.f15024ixm.add(this);
                    mo15101lCixm(transitionValues);
                    if (z) {
                        m15087RSAaYb(this.f14946OXoBRS, viewFindViewById, transitionValues);
                    } else {
                        m15087RSAaYb(this.f14944xb13f1487, viewFindViewById, transitionValues);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f14974jtfZsNJMlC.size(); i2++) {
                View view = (View) this.f14974jtfZsNJMlC.get(i2);
                TransitionValues transitionValues2 = new TransitionValues(view);
                if (z) {
                    mo14971DjtfZs(transitionValues2);
                } else {
                    mo14975qkFVOXoBRSAaY(transitionValues2);
                }
                transitionValues2.f15024ixm.add(this);
                mo15101lCixm(transitionValues2);
                if (z) {
                    m15087RSAaYb(this.f14946OXoBRS, view, transitionValues2);
                } else {
                    m15087RSAaYb(this.f14944xb13f1487, view, transitionValues2);
                }
            }
        } else {
            m15124puWeUzyhK(viewGroup, z);
        }
        if (z || (arrayMap = this.f14967zyhK) == null) {
            return;
        }
        int size = arrayMap.getSize();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add((View) this.f14946OXoBRS.f15027RSAaYb.remove((String) this.f14967zyhK.m2209jtfZsNJMlC(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.f14946OXoBRS.f15027RSAaYb.put((String) this.f14967zyhK.m2204fZsNJMl(i4), view2);
            }
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean m15119sNJMlCixm(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f14957ZsNJMlCixm;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f14948EcrQTnpuWeU;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f14963Cixm;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.f14963Cixm.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f14952XoBRSAaYbLdHgw != null && ViewCompat.m4959ZsNJMlCixm(view) != null && this.f14952XoBRSAaYbLdHgw.contains(ViewCompat.m4959ZsNJMlCixm(view))) {
            return false;
        }
        if ((this.f14968LdHgwGPDjtfZsNJM.size() == 0 && this.f14974jtfZsNJMlC.size() == 0 && (((arrayList = this.f14942lCixm) == null || arrayList.isEmpty()) && ((arrayList2 = this.f14953zyhKqkFVO) == null || arrayList2.isEmpty()))) || this.f14968LdHgwGPDjtfZsNJM.contains(Integer.valueOf(id)) || this.f14974jtfZsNJMlC.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f14953zyhKqkFVO;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.m4959ZsNJMlCixm(view))) {
            return true;
        }
        if (this.f14942lCixm != null) {
            for (int i2 = 0; i2 < this.f14942lCixm.size(); i2++) {
                if (((Class) this.f14942lCixm.get(i2)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public List m15120Cixm() {
        return this.f14942lCixm;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public Rect m15121ixm() {
        EpicenterCallback epicenterCallback = this.f14956SAaYbLdH;
        if (epicenterCallback == null) {
            return null;
        }
        return epicenterCallback.mo15041zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m15122ixm(ArrayMap arrayMap, ArrayMap arrayMap2) {
        for (int i = 0; i < arrayMap.getSize(); i++) {
            TransitionValues transitionValues = (TransitionValues) arrayMap.m2204fZsNJMl(i);
            if (m15119sNJMlCixm(transitionValues.f15023EcrQTnpuWeUzy)) {
                this.f14947zyhKq.add(transitionValues);
                this.f14960YbLdHgwGPDjtfZsN.add(null);
            }
        }
        for (int i2 = 0; i2 < arrayMap2.getSize(); i2++) {
            TransitionValues transitionValues2 = (TransitionValues) arrayMap2.m2204fZsNJMl(i2);
            if (m15119sNJMlCixm(transitionValues2.f15023EcrQTnpuWeUzy)) {
                this.f14960YbLdHgwGPDjtfZsN.add(transitionValues2);
                this.f14947zyhKq.add(null);
            }
        }
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public void mo15123YbLdHgwG(View view) {
        if (this.f14965YbLdHgwG) {
            return;
        }
        int size = this.f14970ixm.size();
        Animator[] animatorArr = (Animator[]) this.f14970ixm.toArray(this.f14975Cixm);
        this.f14975Cixm = f14937EcrQTnpuW;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.f14975Cixm = animatorArr;
        m15140tfZsNJMlCixm(TransitionNotification.f14995RSAaYb, false);
        this.f14976tfZsNJMlCixm = true;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public String[] mo14974YbLdHgw() {
        return null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m15124puWeUzyhK(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f14957ZsNJMlCixm;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f14948EcrQTnpuWeU;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f14963Cixm;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (((Class) this.f14963Cixm.get(i)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    TransitionValues transitionValues = new TransitionValues(view);
                    if (z) {
                        mo14971DjtfZs(transitionValues);
                    } else {
                        mo14975qkFVOXoBRSAaY(transitionValues);
                    }
                    transitionValues.f15024ixm.add(this);
                    mo15101lCixm(transitionValues);
                    if (z) {
                        m15087RSAaYb(this.f14946OXoBRS, view, transitionValues);
                    } else {
                        m15087RSAaYb(this.f14944xb13f1487, view, transitionValues);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f14955eUzyhK;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f14959OXoBRSAa;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f14966YbLdHgw;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (((Class) this.f14966YbLdHgw.get(i2)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                m15124puWeUzyhK(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Transition mo15125zyhKqkFVOX(TransitionListener transitionListener) {
        if (this.f14943 == null) {
            this.f14943 = new ArrayList();
        }
        this.f14943.add(transitionListener);
        return this;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m15126zyhK(Animator animator, final ArrayMap arrayMap) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    arrayMap.remove(animator2);
                    Transition.this.f14970ixm.remove(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f14970ixm.add(animator2);
                }
            });
            m15132jtfZsNJMlC(animator);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Transition m15127LdHgwGPDjtfZsNJM() {
        TransitionSet transitionSet = this.f14972VOXoBRSAaYb;
        return transitionSet != null ? transitionSet.m15127LdHgwGPDjtfZsNJM() : this;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public Transition mo15128MlCixm(View view) {
        this.f14974jtfZsNJMlC.remove(view);
        return this;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m15129ixm(ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3, ArrayMap arrayMap4) {
        View view;
        int size = arrayMap3.getSize();
        for (int i = 0; i < size; i++) {
            View view2 = (View) arrayMap3.m2204fZsNJMl(i);
            if (view2 != null && m15119sNJMlCixm(view2) && (view = (View) arrayMap4.get(arrayMap3.m2209jtfZsNJMlC(i))) != null && m15119sNJMlCixm(view)) {
                TransitionValues transitionValues = (TransitionValues) arrayMap.get(view2);
                TransitionValues transitionValues2 = (TransitionValues) arrayMap2.get(view);
                if (transitionValues != null && transitionValues2 != null) {
                    this.f14947zyhKq.add(transitionValues);
                    this.f14960YbLdHgwGPDjtfZsN.add(transitionValues2);
                    arrayMap.remove(view2);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m15130zyhKq(boolean z) {
        if (z) {
            this.f14946OXoBRS.f15029zyhKqkFVOX.clear();
            this.f14946OXoBRS.f15026EcrQTnpuWeUzy.clear();
            this.f14946OXoBRS.f15028ixm.m2009EcrQTnpuWeUzy();
        } else {
            this.f14944xb13f1487.f15029zyhKqkFVOX.clear();
            this.f14944xb13f1487.f15026EcrQTnpuWeUzy.clear();
            this.f14944xb13f1487.f15028ixm.m2009EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public String m15131AaYbLdHgwGPDjtfZ() {
        return this.f14977hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m15132jtfZsNJMlC(Animator animator) {
        if (animator == null) {
            m15134OXoBRSAaYbL();
            return;
        }
        if (m15113DjtfZsNJMl() >= 0) {
            animator.setDuration(m15113DjtfZsNJMl());
        }
        if (m15107zyhKqkFVO() >= 0) {
            animator.setStartDelay(m15107zyhKqkFVO() + animator.getStartDelay());
        }
        if (m15133xm() != null) {
            animator.setInterpolator(m15133xm());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m15134OXoBRSAaYbL();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public TimeInterpolator m15133xm() {
        return this.f14951RSAaY;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public abstract void mo14975qkFVOXoBRSAaY(TransitionValues transitionValues);

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m15134OXoBRSAaYbL() {
        int i = this.f14950LdHgwGPDjtfZ - 1;
        this.f14950LdHgwGPDjtfZ = i;
        if (i == 0) {
            m15140tfZsNJMlCixm(TransitionNotification.f14994EcrQTnpuWeUzy, false);
            for (int i2 = 0; i2 < this.f14946OXoBRS.f15028ixm.m2012EcrQTnpuWeU(); i2++) {
                View view = (View) this.f14946OXoBRS.f15028ixm.m2022zyhKqkFVOX(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < this.f14944xb13f1487.f15028ixm.m2012EcrQTnpuWeU(); i3++) {
                View view2 = (View) this.f14944xb13f1487.f15028ixm.m2022zyhKqkFVOX(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f14965YbLdHgwG = true;
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public void mo15135JMlC(EpicenterCallback epicenterCallback) {
        this.f14956SAaYbLdH = epicenterCallback;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void mo15136zyhKqkFVOX(ViewGroup viewGroup, TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorMo14972EcrQTnpuWeU;
        Animator animator;
        int i;
        boolean z;
        int i2;
        View view;
        TransitionValues transitionValues;
        Object obj;
        View view2;
        Animator animator2;
        ArrayMap arrayMapM15089jtfZsNJMlC = m15089jtfZsNJMlC();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z2 = m15127LdHgwGPDjtfZsNJM().f14954kFVOXoBRSAaY != null;
        long jMin = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            TransitionValues transitionValues2 = (TransitionValues) arrayList.get(i3);
            TransitionValues transitionValues3 = (TransitionValues) arrayList2.get(i3);
            if (transitionValues2 != null && !transitionValues2.f15024ixm.contains(this)) {
                transitionValues2 = null;
            }
            if (transitionValues3 != null && !transitionValues3.f15024ixm.contains(this)) {
                transitionValues3 = null;
            }
            if (!(transitionValues2 == null && transitionValues3 == null) && ((transitionValues2 == null || transitionValues3 == null || mo15137VOXoBRSAaYb(transitionValues2, transitionValues3)) && (animatorMo14972EcrQTnpuWeU = mo14972EcrQTnpuWeU(viewGroup, transitionValues2, transitionValues3)) != null)) {
                if (transitionValues3 != null) {
                    View view3 = transitionValues3.f15023EcrQTnpuWeUzy;
                    String[] strArrMo14974YbLdHgw = mo14974YbLdHgw();
                    if (strArrMo14974YbLdHgw != null && strArrMo14974YbLdHgw.length > 0) {
                        transitionValues = new TransitionValues(view3);
                        i = size;
                        z = z2;
                        TransitionValues transitionValues4 = (TransitionValues) transitionValuesMaps2.f15029zyhKqkFVOX.get(view3);
                        i2 = i3;
                        if (transitionValues4 != null) {
                            int i4 = 0;
                            while (i4 < strArrMo14974YbLdHgw.length) {
                                Map map = transitionValues.f15025zyhKqkFVOX;
                                int i5 = i4;
                                String str = strArrMo14974YbLdHgw[i5];
                                map.put(str, transitionValues4.f15025zyhKqkFVOX.get(str));
                                i4 = i5 + 1;
                                strArrMo14974YbLdHgw = strArrMo14974YbLdHgw;
                            }
                        }
                        int size2 = arrayMapM15089jtfZsNJMlC.getSize();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                view2 = view3;
                                animator2 = animatorMo14972EcrQTnpuWeU;
                                break;
                            }
                            AnimationInfo animationInfo = (AnimationInfo) arrayMapM15089jtfZsNJMlC.get((Animator) arrayMapM15089jtfZsNJMlC.m2209jtfZsNJMlC(i6));
                            if (animationInfo.f14983ixm != null && animationInfo.f14984zyhKqkFVOX == view3) {
                                view2 = view3;
                                if (animationInfo.f14981EcrQTnpuWeUzy.equals(m15131AaYbLdHgwGPDjtfZ()) && animationInfo.f14983ixm.equals(transitionValues)) {
                                    animator2 = null;
                                    break;
                                }
                            } else {
                                view2 = view3;
                            }
                            i6++;
                            view3 = view2;
                        }
                    } else {
                        view2 = view3;
                        i = size;
                        z = z2;
                        i2 = i3;
                        animator2 = animatorMo14972EcrQTnpuWeU;
                        transitionValues = null;
                    }
                    animator = animator2;
                    view = view2;
                } else {
                    animator = animatorMo14972EcrQTnpuWeU;
                    i = size;
                    z = z2;
                    i2 = i3;
                    view = transitionValues2.f15023EcrQTnpuWeUzy;
                    transitionValues = null;
                }
                if (animator != null) {
                    TransitionPropagation transitionPropagation = this.f14969MlCixm;
                    if (transitionPropagation != null) {
                        long jMo15027ixm = transitionPropagation.mo15027ixm(viewGroup, this, transitionValues2, transitionValues3);
                        sparseIntArray.put(this.f14961Cixm.size(), (int) jMo15027ixm);
                        jMin = Math.min(jMo15027ixm, jMin);
                    }
                    long j = jMin;
                    View view4 = view;
                    TransitionValues transitionValues5 = transitionValues;
                    Animator animator3 = animator;
                    AnimationInfo animationInfo2 = new AnimationInfo(view4, m15131AaYbLdHgwGPDjtfZ(), this, viewGroup.getWindowId(), transitionValues5, animator3);
                    if (z) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator3);
                        obj = animatorSet;
                    } else {
                        obj = animator3;
                    }
                    arrayMapM15089jtfZsNJMlC.put(obj, animationInfo2);
                    this.f14961Cixm.add(obj);
                    jMin = j;
                }
            } else {
                i = size;
                z = z2;
                i2 = i3;
            }
            i3 = i2 + 1;
            size = i;
            z2 = z;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                AnimationInfo animationInfo3 = (AnimationInfo) arrayMapM15089jtfZsNJMlC.get((Animator) this.f14961Cixm.get(sparseIntArray.keyAt(i7)));
                animationInfo3.f14985jtfZsNJMlC.setStartDelay((((long) sparseIntArray.valueAt(i7)) - jMin) + animationInfo3.f14985jtfZsNJMlC.getStartDelay());
            }
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean mo15137VOXoBRSAaYb(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues != null && transitionValues2 != null) {
            String[] strArrMo14974YbLdHgw = mo14974YbLdHgw();
            if (strArrMo14974YbLdHgw != null) {
                for (String str : strArrMo14974YbLdHgw) {
                    if (m15088zyhKq(transitionValues, transitionValues2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = transitionValues.f15025zyhKqkFVOX.keySet().iterator();
                while (it.hasNext()) {
                    if (m15088zyhKq(transitionValues, transitionValues2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m15138Cixm(ArrayMap arrayMap, ArrayMap arrayMap2) {
        TransitionValues transitionValues;
        for (int size = arrayMap.getSize() - 1; size >= 0; size--) {
            View view = (View) arrayMap.m2209jtfZsNJMlC(size);
            if (view != null && m15119sNJMlCixm(view) && (transitionValues = (TransitionValues) arrayMap2.remove(view)) != null && m15119sNJMlCixm(transitionValues.f15023EcrQTnpuWeUzy)) {
                this.f14947zyhKq.add((TransitionValues) arrayMap.m2207puWeUzyhK(size));
                this.f14960YbLdHgwGPDjtfZsN.add(transitionValues);
            }
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m15139Cixm(TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2) {
        ArrayMap arrayMap = new ArrayMap(transitionValuesMaps.f15029zyhKqkFVOX);
        ArrayMap arrayMap2 = new ArrayMap(transitionValuesMaps2.f15029zyhKqkFVOX);
        int i = 0;
        while (true) {
            int[] iArr = this.f14962sNJMlCixm;
            if (i >= iArr.length) {
                m15122ixm(arrayMap, arrayMap2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                m15138Cixm(arrayMap, arrayMap2);
            } else if (i2 == 2) {
                m15129ixm(arrayMap, arrayMap2, transitionValuesMaps.f15027RSAaYb, transitionValuesMaps2.f15027RSAaYb);
            } else if (i2 == 3) {
                m15115YbLdHgwGPDjtfZsN(arrayMap, arrayMap2, transitionValuesMaps.f15026EcrQTnpuWeUzy, transitionValuesMaps2.f15026EcrQTnpuWeUzy);
            } else if (i2 == 4) {
                m15114x6428a58a(arrayMap, arrayMap2, transitionValuesMaps.f15028ixm, transitionValuesMaps2.f15028ixm);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public void m15140tfZsNJMlCixm(TransitionNotification transitionNotification, boolean z) {
        m15105LdHgwGPDjtfZ(this, transitionNotification, z);
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public String mo15141oBRSAaYb(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f14949VOXoBRSAa != -1) {
            sb.append("dur(");
            sb.append(this.f14949VOXoBRSAa);
            sb.append(") ");
        }
        if (this.f14964EcrQTnpuWeUz != -1) {
            sb.append("dly(");
            sb.append(this.f14964EcrQTnpuWeUz);
            sb.append(") ");
        }
        if (this.f14951RSAaY != null) {
            sb.append("interp(");
            sb.append(this.f14951RSAaY);
            sb.append(") ");
        }
        if (this.f14968LdHgwGPDjtfZsNJM.size() > 0 || this.f14974jtfZsNJMlC.size() > 0) {
            sb.append("tgts(");
            if (this.f14968LdHgwGPDjtfZsNJM.size() > 0) {
                for (int i = 0; i < this.f14968LdHgwGPDjtfZsNJM.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f14968LdHgwGPDjtfZsNJM.get(i));
                }
            }
            if (this.f14974jtfZsNJMlC.size() > 0) {
                for (int i2 = 0; i2 < this.f14974jtfZsNJMlC.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f14974jtfZsNJMlC.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public void mo15142jtfZsNJMl(TransitionPropagation transitionPropagation) {
        this.f14969MlCixm = transitionPropagation;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public PathMotion m15143hKqkFVOX() {
        return this.f14945Cixm;
    }
}
