package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.Openable;
import androidx.customview.widget.ViewDragHelper;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup implements Openable {

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public static final boolean f5895hKqkFVOXoB;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static boolean f5897x30d4d93a;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static final boolean f5899jtfZsNJMl;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f5900vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public Matrix f5901RSAaYbLdHg;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final ViewDragHelper f5902lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public Drawable f5903;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f5904xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public Rect f5905Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f5906OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public List f5907zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final ViewDragCallback f5908EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f5909VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public CharSequence f5910LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f5911RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f5912XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final ViewDragHelper f5913zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final AccessibilityViewCommand f5914kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f5915eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public Drawable f5916SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final ViewDragCallback f5917ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public Drawable f5918x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f5919OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public float f5920YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public Drawable f5921Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public DrawerListener f5922sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f5923Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float f5924EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public Object f5925YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f5926YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final ArrayList f5927zyhK;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float f5928LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public Drawable f5929MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public Drawable f5930ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f5931VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public float f5932Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Paint f5933jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public Drawable f5934Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public CharSequence f5935tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ChildAccessibilityDelegate f5936hKqkFVOX;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static final int[] f5898JMlC = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static final int[] f5896EcrQTnpuW = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$1, reason: invalid class name */
    public class AnonymousClass1 implements AccessibilityViewCommand {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ DrawerLayout f5937zyhKqkFVOX;

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo5454zyhKqkFVOX(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            if (!this.f5937zyhKqkFVOX.m5943LdHgwGPDjtfZsNJM(view) || this.f5937zyhKqkFVOX.m5949OXoBRSAaYbL(view) == 2) {
                return false;
            }
            this.f5937zyhKqkFVOX.m5946jtfZsNJMlC(view);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnApplyWindowInsetsListener {
        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).m5920zyhKq(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    public class AccessibilityDelegate extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Rect f5938RSAaYb;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ DrawerLayout f5939oBRSAaY;

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo4772lCixm(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f5895hKqkFVOXoB || DrawerLayout.m5908VOXoBRSAa(view)) {
                return super.mo4772lCixm(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final void m5957RSAaYbLdHgwGP(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2) {
            Rect rect = this.f5938RSAaYb;
            accessibilityNodeInfoCompat2.m5389zyhKq(rect);
            accessibilityNodeInfoCompat.m5396JMlC(rect);
            accessibilityNodeInfoCompat.m5382EcrQTnpuWeUzy(accessibilityNodeInfoCompat2.m5405tfZsNJMlCixm());
            accessibilityNodeInfoCompat.m5337LdHgwGPDj(accessibilityNodeInfoCompat2.m5411hKqkFVOX());
            accessibilityNodeInfoCompat.m5333x30d4d93a(accessibilityNodeInfoCompat2.m5399zyhKqkFVOX());
            accessibilityNodeInfoCompat.m5376qkFVOXoB(accessibilityNodeInfoCompat2.m5373ixm());
            accessibilityNodeInfoCompat.m5329fZsNJMlCixm(accessibilityNodeInfoCompat2.m5339OXoBRS());
            accessibilityNodeInfoCompat.m5407oBRSAaYbLdHgwGPD(accessibilityNodeInfoCompat2.m5401VOXoBRSAaYb());
            accessibilityNodeInfoCompat.m5338Cixm(accessibilityNodeInfoCompat2.m5371Cixm());
            accessibilityNodeInfoCompat.m5410x9b5a29ab(accessibilityNodeInfoCompat2.m5388ixm());
            accessibilityNodeInfoCompat.m5380zyhKqkFVOX(accessibilityNodeInfoCompat2.m5383YbLdHgwGPDjtfZsN());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo4775zyhKqkFVOX(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.mo4775zyhKqkFVOX(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewM5917EcrQTnpuWeU = this.f5939oBRSAaY.m5917EcrQTnpuWeU();
            if (viewM5917EcrQTnpuWeU == null) {
                return true;
            }
            CharSequence charSequenceM5928DjtfZsNJMl = this.f5939oBRSAaY.m5928DjtfZsNJMl(this.f5939oBRSAaY.m5936ixm(viewM5917EcrQTnpuWeU));
            if (charSequenceM5928DjtfZsNJMl == null) {
                return true;
            }
            text.add(charSequenceM5928DjtfZsNJMl);
            return true;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final void m5958zyhKq(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m5908VOXoBRSAa(childAt)) {
                    accessibilityNodeInfoCompat.m5374ixm(childAt);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo4777jtfZsNJMlC(View view, AccessibilityEvent accessibilityEvent) {
            super.mo4777jtfZsNJMlC(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (DrawerLayout.f5895hKqkFVOXoB) {
                super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            } else {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM5317 = AccessibilityNodeInfoCompat.m5317(accessibilityNodeInfoCompat);
                super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompatM5317);
                accessibilityNodeInfoCompat.m5347JMlC(view);
                Object objM4999jtfZsNJMlC = ViewCompat.m4999jtfZsNJMlC(view);
                if (objM4999jtfZsNJMlC instanceof View) {
                    accessibilityNodeInfoCompat.m5390Cixm((View) objM4999jtfZsNJMlC);
                }
                m5957RSAaYbLdHgwGP(accessibilityNodeInfoCompat, accessibilityNodeInfoCompatM5317);
                accessibilityNodeInfoCompatM5317.m5387MlCixm();
                m5958zyhKq(accessibilityNodeInfoCompat, (ViewGroup) view);
            }
            accessibilityNodeInfoCompat.m5333x30d4d93a("androidx.drawerlayout.widget.DrawerLayout");
            accessibilityNodeInfoCompat.m5369HgwGPDjtf(false);
            accessibilityNodeInfoCompat.m5407oBRSAaYbLdHgwGPD(false);
            accessibilityNodeInfoCompat.m5357SAaYbLdH(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5559oBRSAaY);
            accessibilityNodeInfoCompat.m5357SAaYbLdH(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5554jtfZsNJMlC);
        }
    }

    public static final class ChildAccessibilityDelegate extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            if (DrawerLayout.m5908VOXoBRSAa(view)) {
                return;
            }
            accessibilityNodeInfoCompat.m5390Cixm(null);
        }
    }

    public interface DrawerListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo243EcrQTnpuWeUzy(View view);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo244RSAaYb(View view, float f);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo245ixm(int i);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo246zyhKqkFVOX(View view);
    }

    public static abstract class SimpleDrawerListener implements DrawerListener {
        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo243EcrQTnpuWeUzy(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo244RSAaYb(View view, float f) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo245ixm(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo246zyhKqkFVOX(View view) {
        }
    }

    public class ViewDragCallback extends ViewDragHelper.Callback {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ViewDragHelper f5949EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final /* synthetic */ DrawerLayout f5950RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Runnable f5951ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f5952zyhKqkFVOX;

        /* JADX INFO: renamed from: androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback$1, reason: invalid class name */
        public class AnonymousClass1 implements Runnable {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final /* synthetic */ ViewDragCallback f5953hKqkFVOX;

            @Override // java.lang.Runnable
            public void run() {
                this.f5953hKqkFVOX.m5963RSAaYbLdHgwGP();
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo5815EcrQTnpuWeUzy(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo5816DjtfZs(View view, float f, float f2) {
            int i;
            float fM5925lCixm = this.f5950RSAaYb.m5925lCixm(view);
            int width = view.getWidth();
            if (this.f5950RSAaYb.m5937ixm(view, 3)) {
                i = (f > 0.0f || (f == 0.0f && fM5925lCixm > 0.5f)) ? 0 : -width;
            } else {
                int width2 = this.f5950RSAaYb.getWidth();
                if (f < 0.0f || (f == 0.0f && fM5925lCixm > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.f5949EcrQTnpuWeUzy.m5800YbLdHgw(i, view.getTop());
            this.f5950RSAaYb.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo5817RSAaYb(View view) {
            if (this.f5950RSAaYb.m5954jtfZsNJMlC(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo5818fZsNJMl(int i) {
            this.f5950RSAaYb.m5955Cixm(i, this.f5949EcrQTnpuWeUzy.m5807xm());
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m5962EcrQTnpuWeU() {
            this.f5950RSAaYb.removeCallbacks(this.f5951ixm);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo5819lCixm(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).f5942ixm = false;
            m5964zyhKq();
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m5963RSAaYbLdHgwGP() {
            View viewM5945zyhKq;
            int width;
            int iM5805AaYbLdHgwGPDjtfZ = this.f5949EcrQTnpuWeUzy.m5805AaYbLdHgwGPDjtfZ();
            boolean z = this.f5952zyhKqkFVOX == 3;
            if (z) {
                viewM5945zyhKq = this.f5950RSAaYb.m5945zyhKq(3);
                width = (viewM5945zyhKq != null ? -viewM5945zyhKq.getWidth() : 0) + iM5805AaYbLdHgwGPDjtfZ;
            } else {
                viewM5945zyhKq = this.f5950RSAaYb.m5945zyhKq(5);
                width = this.f5950RSAaYb.getWidth() - iM5805AaYbLdHgwGPDjtfZ;
            }
            if (viewM5945zyhKq != null) {
                if (((!z || viewM5945zyhKq.getLeft() >= width) && (z || viewM5945zyhKq.getLeft() <= width)) || this.f5950RSAaYb.m5949OXoBRSAaYbL(viewM5945zyhKq) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) viewM5945zyhKq.getLayoutParams();
                this.f5949EcrQTnpuWeUzy.m5780xb13f1487(viewM5945zyhKq, width, viewM5945zyhKq.getTop());
                layoutParams.f5942ixm = true;
                this.f5950RSAaYb.invalidate();
                m5964zyhKq();
                this.f5950RSAaYb.m5911EcrQTnpuWeUzy();
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public boolean mo5820qkFVOXoB(View view, int i) {
            return this.f5950RSAaYb.m5954jtfZsNJMlC(view) && this.f5950RSAaYb.m5937ixm(view, this.f5952zyhKqkFVOX) && this.f5950RSAaYb.m5949OXoBRSAaYbL(view) == 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo5822puWeUzyhK(int i, int i2) {
            this.f5950RSAaYb.postDelayed(this.f5951ixm, 160L);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public int mo5823zyhKqkFVOX(View view, int i, int i2) {
            if (this.f5950RSAaYb.m5937ixm(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = this.f5950RSAaYb.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo5824YbLdHgwGPDjtfZsN(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (this.f5950RSAaYb.m5937ixm(view, 3) ? i + width : this.f5950RSAaYb.getWidth() - i) / width;
            this.f5950RSAaYb.m5953Cixm(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            this.f5950RSAaYb.invalidate();
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final void m5964zyhKq() {
            View viewM5945zyhKq = this.f5950RSAaYb.m5945zyhKq(this.f5952zyhKqkFVOX == 3 ? 5 : 3);
            if (viewM5945zyhKq != null) {
                this.f5950RSAaYb.m5946jtfZsNJMlC(viewM5945zyhKq);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo5825jtfZsNJMlC(int i, int i2) {
            View viewM5945zyhKq = (i & 1) == 1 ? this.f5950RSAaYb.m5945zyhKq(3) : this.f5950RSAaYb.m5945zyhKq(5);
            if (viewM5945zyhKq == null || this.f5950RSAaYb.m5949OXoBRSAaYbL(viewM5945zyhKq) != 0) {
                return;
            }
            this.f5949EcrQTnpuWeUzy.m5775EcrQTnpuWeUzy(viewM5945zyhKq, i2);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public boolean mo5826qkFVOXoBRSAaY(int i) {
            return false;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f5895hKqkFVOXoB = true;
        f5899jtfZsNJMl = true;
        f5897x30d4d93a = i >= 29;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static boolean m5908VOXoBRSAa(View view) {
        return (ViewCompat.m4987AaYbLdHgwGPDjtfZ(view) == 4 || ViewCompat.m4987AaYbLdHgwGPDjtfZ(view) == 2) ? false : true;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static String m5909sNJMlCixm(int i) {
        if ((i & 3) == 3) {
            return "LEFT";
        }
        return (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static boolean m5910AaYbLdHgwGPDjtfZ(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (!m5954jtfZsNJMlC(childAt)) {
                this.f5927zyhK.add(childAt);
            } else if (m5943LdHgwGPDjtfZsNJM(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
        }
        if (!z) {
            int size = this.f5927zyhK.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) this.f5927zyhK.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.f5927zyhK.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (m5932RSAaYbLdHgwGP() != null || m5954jtfZsNJMlC(view)) {
            ViewCompat.m4947AaYbLdH(view, 4);
        } else {
            ViewCompat.m4947AaYbLdH(view, 1);
        }
        if (f5895hKqkFVOXoB) {
            return;
        }
        ViewCompat.m4955kFVOXoBRSAaY(view, this.f5936hKqkFVOX);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i).getLayoutParams()).f5940EcrQTnpuWeUzy);
        }
        this.f5928LdHgwGPDjtfZsNJM = fMax;
        boolean zM5795qkFVOXoB = this.f5913zyhKqkFVO.m5795qkFVOXoB(true);
        boolean zM5795qkFVOXoB2 = this.f5902lCixm.m5795qkFVOXoB(true);
        if (zM5795qkFVOXoB || zM5795qkFVOXoB2) {
            ViewCompat.m4975YbLdHgwG(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f5928LdHgwGPDjtfZsNJM <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (m5927ZsNJMlCixm(x, y, childAt) && !m5922RSAaY(childAt) && m5933qkFVOXoB(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        int height = getHeight();
        boolean zM5922RSAaY = m5922RSAaY(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i = 0;
        if (zM5922RSAaY) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && m5910AaYbLdHgwGPDjtfZ(childAt) && m5954jtfZsNJMlC(childAt) && childAt.getHeight() >= height) {
                    if (m5937ixm(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.f5928LdHgwGPDjtfZsNJM;
        if (f > 0.0f && zM5922RSAaY) {
            int i4 = this.f5911RSAaY;
            this.f5933jtfZsNJMlC.setColor((i4 & 16777215) | (((int) ((((-16777216) & i4) >>> 24) * f)) << 24));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.f5933jtfZsNJMlC);
            return zDrawChild;
        }
        if (this.f5930ixm != null && m5937ixm(view, 3)) {
            int intrinsicWidth = this.f5930ixm.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f5913zyhKqkFVO.m5805AaYbLdHgwGPDjtfZ(), 1.0f));
            this.f5930ixm.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f5930ixm.setAlpha((int) (fMax * 255.0f));
            this.f5930ixm.draw(canvas);
            return zDrawChild;
        }
        if (this.f5934Cixm != null && m5937ixm(view, 5)) {
            int intrinsicWidth2 = this.f5934Cixm.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f5902lCixm.m5805AaYbLdHgwGPDjtfZ(), 1.0f));
            this.f5934Cixm.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f5934Cixm.setAlpha((int) (fMax2 * 255.0f));
            this.f5934Cixm.draw(canvas);
        }
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (f5899jtfZsNJMl) {
            return this.f5924EcrQTnpuWeUz;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f5918x6428a58a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5915eUzyhK = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5915eUzyhK = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f5900vIEcrQTnpuWeU || this.f5918x6428a58a == null) {
            return;
        }
        Object obj = this.f5925YbLdHgwG;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f5918x6428a58a.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f5918x6428a58a.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewM5797ixm;
        int actionMasked = motionEvent.getActionMasked();
        boolean zM5782OXoBRS = this.f5913zyhKqkFVO.m5782OXoBRS(motionEvent) | this.f5902lCixm.m5782OXoBRS(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m5919lCixm(true);
                this.f5931VOXoBRSAaYb = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m5919lCixm(true);
                    this.f5931VOXoBRSAaYb = false;
                }
            } else if (this.f5913zyhKqkFVO.m5778RSAaYb(3)) {
                this.f5917ZsNJMlCixm.m5962EcrQTnpuWeU();
                this.f5908EcrQTnpuWeU.m5962EcrQTnpuWeU();
            }
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f5920YbLdHgwGPDjtfZsN = x;
            this.f5932Cixm = y;
            z = this.f5928LdHgwGPDjtfZsNJM > 0.0f && (viewM5797ixm = this.f5913zyhKqkFVO.m5797ixm((int) x, (int) y)) != null && m5922RSAaY(viewM5797ixm);
            this.f5931VOXoBRSAaYb = false;
        }
        return zM5782OXoBRS || z || m5956hKqkFVOX() || this.f5931VOXoBRSAaYb;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m5938EcrQTnpuWeUz()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewM5917EcrQTnpuWeU = m5917EcrQTnpuWeU();
        if (viewM5917EcrQTnpuWeU != null && m5949OXoBRSAaYbL(viewM5917EcrQTnpuWeU) == 0) {
            m5940puWeUzyhK();
        }
        return viewM5917EcrQTnpuWeU != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        int i5;
        boolean z2 = true;
        this.f5912XoBRSAaYbLdHgw = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m5922RSAaY(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i8, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m5937ixm(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.f5940EcrQTnpuWeUzy * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        int i9 = i6 - ((int) (layoutParams.f5940EcrQTnpuWeUzy * f3));
                        f = (i6 - i9) / f3;
                        i5 = i9;
                    }
                    boolean z3 = f != layoutParams.f5940EcrQTnpuWeUzy ? z2 : false;
                    int i10 = layoutParams.f5943zyhKqkFVOX & 112;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i14 > i11 - i15) {
                                i12 = (i11 - i15) - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z3) {
                        m5953Cixm(childAt, f);
                    }
                    int i18 = layoutParams.f5940EcrQTnpuWeUzy > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (f5897x30d4d93a && (rootWindowInsets = getRootWindowInsets()) != null) {
            Insets insetsM5238puWeUzyhK = WindowInsetsCompat.m5225xm(rootWindowInsets).m5238puWeUzyhK();
            ViewDragHelper viewDragHelper = this.f5913zyhKqkFVO;
            viewDragHelper.m5794OXoBRSAa(Math.max(viewDragHelper.m5792sNJMlCixm(), insetsM5238puWeUzyhK.f4910zyhKqkFVOX));
            ViewDragHelper viewDragHelper2 = this.f5902lCixm;
            viewDragHelper2.m5794OXoBRSAa(Math.max(viewDragHelper2.m5792sNJMlCixm(), insetsM5238puWeUzyhK.f4909ixm));
        }
        this.f5912XoBRSAaYbLdHgw = false;
        this.f5915eUzyhK = false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewM5945zyhKq;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m5711zyhKqkFVOX());
        int i = savedState.f5944VOXoBRSAa;
        if (i != 0 && (viewM5945zyhKq = m5945zyhKq(i)) != null) {
            m5930OXoBRSAa(viewM5945zyhKq);
        }
        int i2 = savedState.f5945RSAaY;
        if (i2 != 3) {
            m5931YbLdHgwGPDjtfZsN(i2, 3);
        }
        int i3 = savedState.f5947LdHgwGPDjtfZsNJM;
        if (i3 != 3) {
            m5931YbLdHgwGPDjtfZsN(i3, 5);
        }
        int i4 = savedState.f5948jtfZsNJMlC;
        if (i4 != 3) {
            m5931YbLdHgwGPDjtfZsN(i4, 8388611);
        }
        int i5 = savedState.f5946zyhKqkFVO;
        if (i5 != 3) {
            m5931YbLdHgwGPDjtfZsN(i5, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m5934sNJMlCixm();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            int i2 = layoutParams.f5941RSAaYb;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                savedState.f5944VOXoBRSAa = layoutParams.f5943zyhKqkFVOX;
                break;
            }
        }
        savedState.f5945RSAaY = this.f5919OXoBRSAa;
        savedState.f5947LdHgwGPDjtfZsNJM = this.f5926YbLdHgw;
        savedState.f5948jtfZsNJMlC = this.f5906OXoBRS;
        savedState.f5946zyhKqkFVO = this.f5904xb13f1487;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewM5932RSAaYbLdHgwGP;
        this.f5913zyhKqkFVO.m5777lCixm(motionEvent);
        this.f5902lCixm.m5777lCixm(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f5920YbLdHgwGPDjtfZsN = x;
            this.f5932Cixm = y;
            this.f5931VOXoBRSAaYb = false;
        } else if (action == 1) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            View viewM5797ixm = this.f5913zyhKqkFVO.m5797ixm((int) x2, (int) y2);
            if (viewM5797ixm != null && m5922RSAaY(viewM5797ixm)) {
                float f = x2 - this.f5920YbLdHgwGPDjtfZsN;
                float f2 = y2 - this.f5932Cixm;
                int iM5799EcrQTnpuWeUz = this.f5913zyhKqkFVO.m5799EcrQTnpuWeUz();
                z = (f * f) + (f2 * f2) >= ((float) (iM5799EcrQTnpuWeUz * iM5799EcrQTnpuWeUz)) || (viewM5932RSAaYbLdHgwGP = m5932RSAaYbLdHgwGP()) == null || m5949OXoBRSAaYbL(viewM5932RSAaYbLdHgwGP) == 2;
            }
            m5919lCixm(z);
        } else if (action == 3) {
            m5919lCixm(true);
            this.f5931VOXoBRSAaYb = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            m5919lCixm(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f5912XoBRSAaYbLdHgw) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.f5924EcrQTnpuWeUz = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m5954jtfZsNJMlC(childAt)) {
                ViewCompat.m4939x30d4d93a(childAt, this.f5924EcrQTnpuWeUz);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(DrawerListener drawerListener) {
        DrawerListener drawerListener2 = this.f5922sNJMlCixm;
        if (drawerListener2 != null) {
            m5918OXoBRS(drawerListener2);
        }
        if (drawerListener != null) {
            m5941zyhKqkFVOX(drawerListener);
        }
        this.f5922sNJMlCixm = drawerListener;
    }

    public void setDrawerLockMode(int i) {
        m5931YbLdHgwGPDjtfZsN(i, 3);
        m5931YbLdHgwGPDjtfZsN(i, 5);
    }

    public void setScrimColor(int i) {
        this.f5911RSAaY = i;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f5918x6428a58a = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.f5918x6428a58a = new ColorDrawable(i);
        invalidate();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m5911EcrQTnpuWeUzy() {
        if (this.f5931VOXoBRSAaYb) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f5931VOXoBRSAaYb = true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m5912DjtfZs(View view, float f) {
        List list = this.f5907zyhKq;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((DrawerListener) this.f5907zyhKq.get(size)).mo244RSAaYb(view, f);
            }
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean m5913lCixm(View view) {
        if (m5954jtfZsNJMlC(view)) {
            return ((LayoutParams) view.getLayoutParams()).f5940EcrQTnpuWeUzy > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m5914RSAaYb(int i) {
        m5951oBRSAaY(i, true);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m5915fZsNJMl(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f5941RSAaYb & 1) == 1) {
            layoutParams.f5941RSAaYb = 0;
            List list = this.f5907zyhKq;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f5907zyhKq.get(size)).mo243EcrQTnpuWeUzy(view);
                }
            }
            m5944ixm(view, false);
            m5929x6428a58a(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Drawable m5916xb13f1487() {
        int iM4974EcrQTnpuWeUz = ViewCompat.m4974EcrQTnpuWeUz(this);
        if (iM4974EcrQTnpuWeUz == 0) {
            Drawable drawable = this.f5903;
            if (drawable != null) {
                m5921EcrQTnpuWeU(drawable, iM4974EcrQTnpuWeUz);
                return this.f5903;
            }
        } else {
            Drawable drawable2 = this.f5921Cixm;
            if (drawable2 != null) {
                m5921EcrQTnpuWeU(drawable2, iM4974EcrQTnpuWeUz);
                return this.f5921Cixm;
            }
        }
        return this.f5929MlCixm;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public View m5917EcrQTnpuWeU() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m5954jtfZsNJMlC(childAt) && m5913lCixm(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m5918OXoBRS(DrawerListener drawerListener) {
        List list;
        if (drawerListener == null || (list = this.f5907zyhKq) == null) {
            return;
        }
        list.remove(drawerListener);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m5919lCixm(boolean z) {
        int childCount = getChildCount();
        boolean zM5780xb13f1487 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (m5954jtfZsNJMlC(childAt) && (!z || layoutParams.f5942ixm)) {
                zM5780xb13f1487 |= m5937ixm(childAt, 3) ? this.f5913zyhKqkFVO.m5780xb13f1487(childAt, -childAt.getWidth(), childAt.getTop()) : this.f5902lCixm.m5780xb13f1487(childAt, getWidth(), childAt.getTop());
                layoutParams.f5942ixm = false;
            }
        }
        this.f5917ZsNJMlCixm.m5962EcrQTnpuWeU();
        this.f5908EcrQTnpuWeU.m5962EcrQTnpuWeU();
        if (zM5780xb13f1487) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m5920zyhKq(Object obj, boolean z) {
        this.f5925YbLdHgwG = obj;
        this.f5900vIEcrQTnpuWeU = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m5921EcrQTnpuWeU(Drawable drawable, int i) {
        if (drawable == null || !DrawableCompat.m4339puWeUzyhK(drawable)) {
            return;
        }
        DrawableCompat.m4337qkFVOXoB(drawable, i);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean m5922RSAaY(View view) {
        return ((LayoutParams) view.getLayoutParams()).f5943zyhKqkFVOX == 0;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m5923XoBRSAaYbLdHgw(int i) {
        m5926eUzyhK(i, true);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean m5924zyhKqkFVO(int i) {
        View viewM5945zyhKq = m5945zyhKq(i);
        if (viewM5945zyhKq != null) {
            return m5913lCixm(viewM5945zyhKq);
        }
        return false;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public float m5925lCixm(View view) {
        return ((LayoutParams) view.getLayoutParams()).f5940EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m5926eUzyhK(int i, boolean z) {
        View viewM5945zyhKq = m5945zyhKq(i);
        if (viewM5945zyhKq != null) {
            m5939YbLdHgw(viewM5945zyhKq, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m5909sNJMlCixm(i));
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean m5927ZsNJMlCixm(float f, float f2, View view) {
        if (this.f5905Cixm == null) {
            this.f5905Cixm = new Rect();
        }
        view.getHitRect(this.f5905Cixm);
        return this.f5905Cixm.contains((int) f, (int) f2);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public CharSequence m5928DjtfZsNJMl(int i) {
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(i, ViewCompat.m4974EcrQTnpuWeUz(this));
        if (iM4834EcrQTnpuWeUzy == 3) {
            return this.f5910LdHgwGPDjtfZ;
        }
        if (iM4834EcrQTnpuWeUzy == 5) {
            return this.f5935tfZsNJMlCixm;
        }
        return null;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m5929x6428a58a(View view) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5563hKqkFVOX;
        ViewCompat.m4966Cixm(view, accessibilityActionCompat.m5412EcrQTnpuWeUzy());
        if (!m5943LdHgwGPDjtfZsNJM(view) || m5949OXoBRSAaYbL(view) == 2) {
            return;
        }
        ViewCompat.m4958SAaYbLdH(view, accessibilityActionCompat, null, this.f5914kFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m5930OXoBRSAa(View view) {
        m5939YbLdHgw(view, true);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m5931YbLdHgwGPDjtfZsN(int i, int i2) {
        View viewM5945zyhKq;
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(i2, ViewCompat.m4974EcrQTnpuWeUz(this));
        if (i2 == 3) {
            this.f5919OXoBRSAa = i;
        } else if (i2 == 5) {
            this.f5926YbLdHgw = i;
        } else if (i2 == 8388611) {
            this.f5906OXoBRS = i;
        } else if (i2 == 8388613) {
            this.f5904xb13f1487 = i;
        }
        if (i != 0) {
            (iM4834EcrQTnpuWeUzy == 3 ? this.f5913zyhKqkFVO : this.f5902lCixm).m5802zyhKqkFVOX();
        }
        if (i != 1) {
            if (i == 2 && (viewM5945zyhKq = m5945zyhKq(iM4834EcrQTnpuWeUzy)) != null) {
                m5930OXoBRSAa(viewM5945zyhKq);
                return;
            }
            return;
        }
        View viewM5945zyhKq2 = m5945zyhKq(iM4834EcrQTnpuWeUzy);
        if (viewM5945zyhKq2 != null) {
            m5946jtfZsNJMlC(viewM5945zyhKq2);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public View m5932RSAaYbLdHgwGP() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).f5941RSAaYb & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m5933qkFVOXoB(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventM5947xm = m5947xm(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventM5947xm);
            motionEventM5947xm.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m5934sNJMlCixm() {
        if (f5899jtfZsNJMl) {
            return;
        }
        this.f5930ixm = m5916xb13f1487();
        this.f5934Cixm = m5952VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m5935Cixm(View view, float f) {
        float fM5925lCixm = m5925lCixm(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (fM5925lCixm * width));
        if (!m5937ixm(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m5953Cixm(view, f);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int m5936ixm(View view) {
        return GravityCompat.m4834EcrQTnpuWeUzy(((LayoutParams) view.getLayoutParams()).f5943zyhKqkFVOX, ViewCompat.m4974EcrQTnpuWeUz(this));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m5937ixm(View view, int i) {
        return (m5936ixm(view) & i) == i;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean m5938EcrQTnpuWeUz() {
        return m5917EcrQTnpuWeU() != null;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m5939YbLdHgw(View view, boolean z) {
        if (!m5954jtfZsNJMlC(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f5915eUzyhK) {
            layoutParams.f5940EcrQTnpuWeUzy = 1.0f;
            layoutParams.f5941RSAaYb = 1;
            m5944ixm(view, true);
            m5929x6428a58a(view);
        } else if (z) {
            layoutParams.f5941RSAaYb |= 2;
            if (m5937ixm(view, 3)) {
                this.f5913zyhKqkFVO.m5780xb13f1487(view, 0, view.getTop());
            } else {
                this.f5902lCixm.m5780xb13f1487(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m5935Cixm(view, 1.0f);
            m5955Cixm(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m5940puWeUzyhK() {
        m5919lCixm(false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m5941zyhKqkFVOX(DrawerListener drawerListener) {
        if (drawerListener == null) {
            return;
        }
        if (this.f5907zyhKq == null) {
            this.f5907zyhKq = new ArrayList();
        }
        this.f5907zyhKq.add(drawerListener);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m5942YbLdHgwGPDjtfZsN(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f5941RSAaYb & 1) == 0) {
            layoutParams.f5941RSAaYb = 1;
            List list = this.f5907zyhKq;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f5907zyhKq.get(size)).mo246zyhKqkFVOX(view);
                }
            }
            m5944ixm(view, true);
            m5929x6428a58a(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean m5943LdHgwGPDjtfZsNJM(View view) {
        if (m5954jtfZsNJMlC(view)) {
            return (((LayoutParams) view.getLayoutParams()).f5941RSAaYb & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m5944ixm(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m5954jtfZsNJMlC(childAt)) && !(z && childAt == view)) {
                ViewCompat.m4947AaYbLdH(childAt, 4);
            } else {
                ViewCompat.m4947AaYbLdH(childAt, 1);
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public View m5945zyhKq(int i) {
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(i, ViewCompat.m4974EcrQTnpuWeUz(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m5936ixm(childAt) & 7) == iM4834EcrQTnpuWeUzy) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m5946jtfZsNJMlC(View view) {
        m5948qkFVOXoBRSAaY(view, true);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final MotionEvent m5947xm(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f5901RSAaYbLdHg == null) {
                this.f5901RSAaYbLdHg = new Matrix();
            }
            matrix.invert(this.f5901RSAaYbLdHg);
            motionEventObtain.transform(this.f5901RSAaYbLdHg);
        }
        return motionEventObtain;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m5948qkFVOXoBRSAaY(View view, boolean z) {
        if (!m5954jtfZsNJMlC(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f5915eUzyhK) {
            layoutParams.f5940EcrQTnpuWeUzy = 0.0f;
            layoutParams.f5941RSAaYb = 0;
        } else if (z) {
            layoutParams.f5941RSAaYb |= 4;
            if (m5937ixm(view, 3)) {
                this.f5913zyhKqkFVO.m5780xb13f1487(view, -view.getWidth(), view.getTop());
            } else {
                this.f5902lCixm.m5780xb13f1487(view, getWidth(), view.getTop());
            }
        } else {
            m5935Cixm(view, 0.0f);
            m5955Cixm(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int m5949OXoBRSAaYbL(View view) {
        if (m5954jtfZsNJMlC(view)) {
            return m5950zyhKqkFVOX(((LayoutParams) view.getLayoutParams()).f5943zyhKqkFVOX);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int m5950zyhKqkFVOX(int i) {
        int iM4974EcrQTnpuWeUz = ViewCompat.m4974EcrQTnpuWeUz(this);
        if (i == 3) {
            int i2 = this.f5919OXoBRSAa;
            if (i2 != 3) {
                return i2;
            }
            int i3 = iM4974EcrQTnpuWeUz == 0 ? this.f5906OXoBRS : this.f5904xb13f1487;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.f5926YbLdHgw;
            if (i4 != 3) {
                return i4;
            }
            int i5 = iM4974EcrQTnpuWeUz == 0 ? this.f5904xb13f1487 : this.f5906OXoBRS;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.f5906OXoBRS;
            if (i6 != 3) {
                return i6;
            }
            int i7 = iM4974EcrQTnpuWeUz == 0 ? this.f5919OXoBRSAa : this.f5926YbLdHgw;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.f5904xb13f1487;
        if (i8 != 3) {
            return i8;
        }
        int i9 = iM4974EcrQTnpuWeUz == 0 ? this.f5926YbLdHgw : this.f5919OXoBRSAa;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m5951oBRSAaY(int i, boolean z) {
        View viewM5945zyhKq = m5945zyhKq(i);
        if (viewM5945zyhKq != null) {
            m5948qkFVOXoBRSAaY(viewM5945zyhKq, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m5909sNJMlCixm(i));
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final Drawable m5952VOXoBRSAaYb() {
        int iM4974EcrQTnpuWeUz = ViewCompat.m4974EcrQTnpuWeUz(this);
        if (iM4974EcrQTnpuWeUz == 0) {
            Drawable drawable = this.f5921Cixm;
            if (drawable != null) {
                m5921EcrQTnpuWeU(drawable, iM4974EcrQTnpuWeUz);
                return this.f5921Cixm;
            }
        } else {
            Drawable drawable2 = this.f5903;
            if (drawable2 != null) {
                m5921EcrQTnpuWeU(drawable2, iM4974EcrQTnpuWeUz);
                return this.f5903;
            }
        }
        return this.f5916SAaYbLdH;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m5953Cixm(View view, float f) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f == layoutParams.f5940EcrQTnpuWeUzy) {
            return;
        }
        layoutParams.f5940EcrQTnpuWeUzy = f;
        m5912DjtfZs(view, f);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean m5954jtfZsNJMlC(View view) {
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(((LayoutParams) view.getLayoutParams()).f5943zyhKqkFVOX, ViewCompat.m4974EcrQTnpuWeUz(view));
        return ((iM4834EcrQTnpuWeUzy & 3) == 0 && (iM4834EcrQTnpuWeUzy & 5) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m5955Cixm(int i, View view) {
        int i2;
        int iM5785VOXoBRSAa = this.f5913zyhKqkFVO.m5785VOXoBRSAa();
        int iM5785VOXoBRSAa2 = this.f5902lCixm.m5785VOXoBRSAa();
        if (iM5785VOXoBRSAa == 1 || iM5785VOXoBRSAa2 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (iM5785VOXoBRSAa != 2 && iM5785VOXoBRSAa2 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f = ((LayoutParams) view.getLayoutParams()).f5940EcrQTnpuWeUzy;
            if (f == 0.0f) {
                m5915fZsNJMl(view);
            } else if (f == 1.0f) {
                m5942YbLdHgwGPDjtfZsN(view);
            }
        }
        if (i2 != this.f5923Cixm) {
            this.f5923Cixm = i2;
            List list = this.f5907zyhKq;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f5907zyhKq.get(size)).mo245ixm(i2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m5956hKqkFVOX() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).f5942ixm) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z = this.f5925YbLdHgwG != null && ViewCompat.m4960sNJMlCixm(this);
        int iM4974EcrQTnpuWeUz = ViewCompat.m4974EcrQTnpuWeUz(this);
        int childCount = getChildCount();
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(layoutParams.f5943zyhKqkFVOX, iM4974EcrQTnpuWeUz);
                    if (ViewCompat.m4960sNJMlCixm(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f5925YbLdHgwG;
                        if (iM4834EcrQTnpuWeUzy == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iM4834EcrQTnpuWeUzy == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f5925YbLdHgwG;
                        if (iM4834EcrQTnpuWeUzy == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iM4834EcrQTnpuWeUzy == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m5922RSAaY(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else {
                    if (!m5954jtfZsNJMlC(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f5899jtfZsNJMl) {
                        float fM4956lCixm = ViewCompat.m4956lCixm(childAt);
                        float f = this.f5924EcrQTnpuWeUz;
                        if (fM4956lCixm != f) {
                            ViewCompat.m4939x30d4d93a(childAt, f);
                        }
                    }
                    int iM5936ixm = m5936ixm(childAt) & 7;
                    boolean z4 = iM5936ixm == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException(Rmgpdv.RlOtDes + m5909sNJMlCixm(iM5936ixm) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.f5909VOXoBRSAa + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
        }
    }

    public void setStatusBarBackground(int i) {
        this.f5918x6428a58a = i != 0 ? ContextCompat.m4036oBRSAaY(getContext(), i) : null;
        invalidate();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f5940EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f5941RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f5942ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f5943zyhKqkFVOX;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5943zyhKqkFVOX = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f5896EcrQTnpuW);
            this.f5943zyhKqkFVOX = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f5943zyhKqkFVOX = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f5943zyhKqkFVOX = 0;
            this.f5943zyhKqkFVOX = layoutParams.f5943zyhKqkFVOX;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5943zyhKqkFVOX = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5943zyhKqkFVOX = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.drawerlayout.widget.DrawerLayout.SavedState.1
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
        public int f5944VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int f5945RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public int f5946zyhKqkFVO;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int f5947LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int f5948jtfZsNJMlC;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5944VOXoBRSAa = 0;
            this.f5944VOXoBRSAa = parcel.readInt();
            this.f5945RSAaY = parcel.readInt();
            this.f5947LdHgwGPDjtfZsNJM = parcel.readInt();
            this.f5948jtfZsNJMlC = parcel.readInt();
            this.f5946zyhKqkFVO = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f5944VOXoBRSAa);
            parcel.writeInt(this.f5945RSAaY);
            parcel.writeInt(this.f5947LdHgwGPDjtfZsNJM);
            parcel.writeInt(this.f5948jtfZsNJMlC);
            parcel.writeInt(this.f5946zyhKqkFVO);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f5944VOXoBRSAa = 0;
        }
    }
}
