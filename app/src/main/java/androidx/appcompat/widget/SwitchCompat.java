package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.CompoundButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.emoji2.text.EmojiCompat;
import com.dev47apps.obsdroidcam.zyhKqkFV;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton implements EmojiCompatConfigurationView {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public int f1613vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public ColorStateList f1614RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public ObjectAnimator f1615hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public PorterDuff.Mode f1616lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public TransformationMethod f1617EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public int f1618;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public EmojiCompatInitCallback f1619x30d4d93a;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public CharSequence f1620xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final TextPaint f1621Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public CharSequence f1622OXoBRS;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final Rect f1623AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f1624zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f1625EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public PorterDuff.Mode f1626VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public float f1627LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f1628RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f1629XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ColorStateList f1630zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public Layout f1631kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f1632eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int f1633SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f1634ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public float f1635x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f1636OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f1637YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public int f1638Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f1639sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f1640Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ColorStateList f1641EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public int f1642YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public CharSequence f1643YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public boolean f1644zyhK;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f1645LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int f1646MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public VelocityTracker f1647ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public Layout f1648JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public CharSequence f1649VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public float f1650Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Drawable f1651jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f1652Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int f1653tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public AppCompatEmojiTextHelper f1654jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Drawable f1655hKqkFVOX;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static final Property f1612oBRSAaYb = new Property<SwitchCompat, Float>(Float.class, "thumbPos") { // from class: androidx.appcompat.widget.SwitchCompat.1
        @Override // android.util.Property
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f1627LdHgwGPDjtfZ);
        }
    };

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public static final int[] f1611xm = {R.attr.state_checked};

    public static class EmojiCompatInitCallback extends EmojiCompat.InitCallback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Reference f1656zyhKqkFVOX;

        public EmojiCompatInitCallback(SwitchCompat switchCompat) {
            this.f1656zyhKqkFVOX = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo1507EcrQTnpuWeUzy() {
            SwitchCompat switchCompat = (SwitchCompat) this.f1656zyhKqkFVOX.get();
            if (switchCompat != null) {
                switchCompat.m1495fZsNJMl();
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo1508zyhKqkFVOX(Throwable th) {
            SwitchCompat switchCompat = (SwitchCompat) this.f1656zyhKqkFVOX.get();
            if (switchCompat != null) {
                switchCompat.m1495fZsNJMl();
            }
        }
    }

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1657EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f1658DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f1659RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f1660fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f1661lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f1662qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f1663ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f1664puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1665zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f1666YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f1667zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f1668jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f1669qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f1670oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void readProperties(SwitchCompat switchCompat, PropertyReader propertyReader) {
            if (!this.f1665zyhKqkFVOX) {
                throw zyhKqkFV.m23769zyhKqkFVOX();
            }
            propertyReader.readObject(this.f1657EcrQTnpuWeUzy, switchCompat.getTextOff());
            propertyReader.readObject(this.f1663ixm, switchCompat.getTextOn());
            propertyReader.readObject(this.f1659RSAaYb, switchCompat.getThumbDrawable());
            propertyReader.readBoolean(this.f1670oBRSAaY, switchCompat.getShowText());
            propertyReader.readBoolean(this.f1668jtfZsNJMlC, switchCompat.getSplitTrack());
            propertyReader.readInt(this.f1669qkFVOXoBRSAaY, switchCompat.getSwitchMinWidth());
            propertyReader.readInt(this.f1664puWeUzyhK, switchCompat.getSwitchPadding());
            propertyReader.readInt(this.f1661lCixm, switchCompat.getThumbTextPadding());
            propertyReader.readObject(this.f1660fZsNJMl, switchCompat.getThumbTintList());
            propertyReader.readObject(this.f1666YbLdHgwGPDjtfZsN, switchCompat.getThumbTintMode());
            propertyReader.readObject(this.f1658DjtfZs, switchCompat.getTrackDrawable());
            propertyReader.readObject(this.f1662qkFVOXoB, switchCompat.getTrackTintList());
            propertyReader.readObject(this.f1667zyhKq, switchCompat.getTrackTintMode());
        }

        public void mapProperties(PropertyMapper propertyMapper) {
            this.f1657EcrQTnpuWeUzy = propertyMapper.mapObject("textOff", R.attr.textOff);
            this.f1663ixm = propertyMapper.mapObject("textOn", R.attr.textOn);
            this.f1659RSAaYb = propertyMapper.mapObject("thumb", R.attr.thumb);
            this.f1670oBRSAaY = propertyMapper.mapBoolean("showText", androidx.appcompat.R.attr.showText);
            this.f1668jtfZsNJMlC = propertyMapper.mapBoolean("splitTrack", androidx.appcompat.R.attr.splitTrack);
            this.f1669qkFVOXoBRSAaY = propertyMapper.mapInt("switchMinWidth", androidx.appcompat.R.attr.switchMinWidth);
            this.f1664puWeUzyhK = propertyMapper.mapInt("switchPadding", androidx.appcompat.R.attr.switchPadding);
            this.f1661lCixm = propertyMapper.mapInt("thumbTextPadding", androidx.appcompat.R.attr.thumbTextPadding);
            this.f1660fZsNJMl = propertyMapper.mapObject("thumbTint", androidx.appcompat.R.attr.thumbTint);
            this.f1666YbLdHgwGPDjtfZsN = propertyMapper.mapObject("thumbTintMode", androidx.appcompat.R.attr.thumbTintMode);
            this.f1658DjtfZs = propertyMapper.mapObject(bSkeQy.tnq, androidx.appcompat.R.attr.track);
            this.f1662qkFVOXoB = propertyMapper.mapObject("trackTint", androidx.appcompat.R.attr.trackTint);
            this.f1667zyhKq = propertyMapper.mapObject("trackTintMode", androidx.appcompat.R.attr.trackTintMode);
            this.f1665zyhKqkFVOX = true;
        }
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f1654jtfZsNJMl == null) {
            this.f1654jtfZsNJMl = new AppCompatEmojiTextHelper(this);
        }
        return this.f1654jtfZsNJMl;
    }

    private boolean getTargetCheckedState() {
        return this.f1627LdHgwGPDjtfZ > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((ViewUtils.m1630EcrQTnpuWeUzy(this) ? 1.0f - this.f1627LdHgwGPDjtfZ : this.f1627LdHgwGPDjtfZ) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f1651jtfZsNJMlC;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f1623AaYbLdH;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f1655hKqkFVOX;
        Rect rectM1257RSAaYb = drawable2 != null ? DrawableUtils.m1257RSAaYb(drawable2) : DrawableUtils.f1344ixm;
        return ((((this.f1653tfZsNJMlCixm - this.f1613vIEcrQTnpuWeU) - rect.left) - rect.right) - rectM1257RSAaYb.left) - rectM1257RSAaYb.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f1620xb13f1487 = charSequence;
        this.f1649VOXoBRSAaYb = m1503qkFVOXoBRSAaY(charSequence);
        this.f1648JMlC = null;
        if (this.f1639sNJMlCixm) {
            m1497qkFVOXoB();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f1643YbLdHgw = charSequence;
        this.f1622OXoBRS = m1503qkFVOXoBRSAaY(charSequence);
        this.f1631kFVOXoBRSAaY = null;
        if (this.f1639sNJMlCixm) {
            m1497qkFVOXoB();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static float m1491jtfZsNJMlC(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        int i2;
        Rect rect = this.f1623AaYbLdH;
        int i3 = this.f1618;
        int i4 = this.f1638Cixm;
        int i5 = this.f1646MlCixm;
        int i6 = this.f1633SAaYbLdH;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.f1655hKqkFVOX;
        Rect rectM1257RSAaYb = drawable != null ? DrawableUtils.m1257RSAaYb(drawable) : DrawableUtils.f1344ixm;
        Drawable drawable2 = this.f1651jtfZsNJMlC;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (rectM1257RSAaYb != null) {
                int i8 = rectM1257RSAaYb.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rectM1257RSAaYb.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rectM1257RSAaYb.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rectM1257RSAaYb.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                this.f1651jtfZsNJMlC.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            this.f1651jtfZsNJMlC.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.f1655hKqkFVOX;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.f1613vIEcrQTnpuWeU + rect.right;
            this.f1655hKqkFVOX.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                DrawableCompat.m4331DjtfZs(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f1655hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4341YbLdHgwGPDjtfZsN(drawable, f, f2);
        }
        Drawable drawable2 = this.f1651jtfZsNJMlC;
        if (drawable2 != null) {
            DrawableCompat.m4341YbLdHgwGPDjtfZsN(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1655hKqkFVOX;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f1651jtfZsNJMlC;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!ViewUtils.m1630EcrQTnpuWeUzy(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f1653tfZsNJMlCixm;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1632eUzyhK : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (ViewUtils.m1630EcrQTnpuWeUzy(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f1653tfZsNJMlCixm;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1632eUzyhK : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m5656EcrQTnpuWeU(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f1639sNJMlCixm;
    }

    public boolean getSplitTrack() {
        return this.f1636OXoBRSAa;
    }

    public int getSwitchMinWidth() {
        return this.f1629XoBRSAaYbLdHgw;
    }

    public int getSwitchPadding() {
        return this.f1632eUzyhK;
    }

    public CharSequence getTextOff() {
        return this.f1620xb13f1487;
    }

    public CharSequence getTextOn() {
        return this.f1643YbLdHgw;
    }

    public Drawable getThumbDrawable() {
        return this.f1655hKqkFVOX;
    }

    public final float getThumbPosition() {
        return this.f1627LdHgwGPDjtfZ;
    }

    public int getThumbTextPadding() {
        return this.f1640Cixm;
    }

    public ColorStateList getThumbTintList() {
        return this.f1641EcrQTnpuWeUz;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f1626VOXoBRSAa;
    }

    public Drawable getTrackDrawable() {
        return this.f1651jtfZsNJMlC;
    }

    public ColorStateList getTrackTintList() {
        return this.f1630zyhKqkFVO;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f1616lCixm;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1655hKqkFVOX;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1651jtfZsNJMlC;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f1615hKqkFVOXoB;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f1615hKqkFVOXoB.end();
        this.f1615hKqkFVOXoB = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1611xm);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f1623AaYbLdH;
        Drawable drawable = this.f1651jtfZsNJMlC;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.f1638Cixm;
        int i2 = this.f1633SAaYbLdH;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.f1655hKqkFVOX;
        if (drawable != null) {
            if (!this.f1636OXoBRSAa || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM1257RSAaYb = DrawableUtils.m1257RSAaYb(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM1257RSAaYb.left;
                rect.right -= rectM1257RSAaYb.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f1631kFVOXoBRSAaY : this.f1648JMlC;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f1614RSAaYbLdHg;
            if (colorStateList != null) {
                this.f1621Cixm.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f1621Cixm.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f1643YbLdHgw : this.f1620xb13f1487;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int i5;
        int paddingTop;
        int height;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.f1655hKqkFVOX != null) {
            Rect rect = this.f1623AaYbLdH;
            Drawable drawable = this.f1651jtfZsNJMlC;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM1257RSAaYb = DrawableUtils.m1257RSAaYb(this.f1655hKqkFVOX);
            iMax = Math.max(0, rectM1257RSAaYb.left - rect.left);
            iMax2 = Math.max(0, rectM1257RSAaYb.right - rect.right);
        } else {
            iMax = 0;
        }
        if (ViewUtils.m1630EcrQTnpuWeUzy(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f1653tfZsNJMlCixm + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f1653tfZsNJMlCixm) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i5 = this.f1642YbLdHgwG;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f1642YbLdHgwG;
            }
            this.f1618 = paddingLeft;
            this.f1638Cixm = paddingTop;
            this.f1633SAaYbLdH = height;
            this.f1646MlCixm = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i5 = this.f1642YbLdHgwG;
        paddingTop = paddingTop2 - (i5 / 2);
        height = i5 + paddingTop;
        this.f1618 = paddingLeft;
        this.f1638Cixm = paddingTop;
        this.f1633SAaYbLdH = height;
        this.f1646MlCixm = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f1639sNJMlCixm) {
            if (this.f1631kFVOXoBRSAaY == null) {
                this.f1631kFVOXoBRSAaY = m1496lCixm(this.f1622OXoBRS);
            }
            if (this.f1648JMlC == null) {
                this.f1648JMlC = m1496lCixm(this.f1649VOXoBRSAaYb);
            }
        }
        Rect rect = this.f1623AaYbLdH;
        Drawable drawable = this.f1655hKqkFVOX;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f1655hKqkFVOX.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f1655hKqkFVOX.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f1613vIEcrQTnpuWeU = Math.max(this.f1639sNJMlCixm ? Math.max(this.f1631kFVOXoBRSAaY.getWidth(), this.f1648JMlC.getWidth()) + (this.f1640Cixm * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f1651jtfZsNJMlC;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f1651jtfZsNJMlC.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f1655hKqkFVOX;
        if (drawable3 != null) {
            Rect rectM1257RSAaYb = DrawableUtils.m1257RSAaYb(drawable3);
            iMax = Math.max(iMax, rectM1257RSAaYb.left);
            iMax2 = Math.max(iMax2, rectM1257RSAaYb.right);
        }
        int iMax3 = this.f1644zyhK ? Math.max(this.f1629XoBRSAaYbLdHgw, (this.f1613vIEcrQTnpuWeU * 2) + iMax + iMax2) : this.f1629XoBRSAaYbLdHgw;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f1653tfZsNJMlCixm = iMax3;
        this.f1642YbLdHgwG = iMax4;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f1643YbLdHgw : this.f1620xb13f1487;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        this.f1647ixm.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (isEnabled() && m1499puWeUzyhK(x, y)) {
                this.f1624zyhKq = 1;
                this.f1650Cixm = x;
                this.f1635x6428a58a = y;
            }
        } else if (actionMasked == 1) {
            if (this.f1624zyhKq == 2) {
                m1502zyhKq(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f1624zyhKq = 0;
            this.f1647ixm.clear();
        } else if (actionMasked == 2) {
            int i = this.f1624zyhKq;
            if (i == 1) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.f1650Cixm) > this.f1637YbLdHgwGPDjtfZsN || Math.abs(y2 - this.f1635x6428a58a) > this.f1637YbLdHgwGPDjtfZsN) {
                    this.f1624zyhKq = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f1650Cixm = x2;
                    this.f1635x6428a58a = y2;
                    return true;
                }
            } else if (i == 2) {
                float x3 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f2 = x3 - this.f1650Cixm;
                if (thumbScrollRange != 0) {
                    f = f2 / thumbScrollRange;
                } else {
                    f = f2 > 0.0f ? 1.0f : -1.0f;
                }
                if (ViewUtils.m1630EcrQTnpuWeUzy(this)) {
                    f = -f;
                }
                float fM1491jtfZsNJMlC = m1491jtfZsNJMlC(this.f1627LdHgwGPDjtfZ + f, 0.0f, 1.0f);
                if (fM1491jtfZsNJMlC != this.f1627LdHgwGPDjtfZ) {
                    this.f1650Cixm = x3;
                    setThumbPosition(fM1491jtfZsNJMlC);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f1624zyhKq == 2) {
                m1502zyhKq(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f1624zyhKq = 0;
            this.f1647ixm.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m1066RSAaYb(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            m1493DjtfZs();
        } else {
            m1501YbLdHgwGPDjtfZsN();
        }
        if (getWindowToken() != null && isLaidOut()) {
            m1500zyhKqkFVOX(zIsChecked);
        } else {
            m1494RSAaYb();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m5667zyhKqkFVOX(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m1070oBRSAaY(z);
        setTextOnInternal(this.f1643YbLdHgw);
        setTextOffInternal(this.f1620xb13f1487);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.f1644zyhK = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1068zyhKqkFVOX(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.f1639sNJMlCixm != z) {
            this.f1639sNJMlCixm = z;
            requestLayout();
            if (z) {
                m1497qkFVOXoB();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.f1636OXoBRSAa = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.f1629XoBRSAaYbLdHgw = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.f1632eUzyhK = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f1621Cixm.getTypeface() == null || this.f1621Cixm.getTypeface().equals(typeface)) && (this.f1621Cixm.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f1621Cixm.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        m1501YbLdHgwGPDjtfZsN();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            m1493DjtfZs();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1655hKqkFVOX;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1655hKqkFVOX = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.f1627LdHgwGPDjtfZ = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.f1640Cixm = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f1641EcrQTnpuWeUz = colorStateList;
        this.f1628RSAaY = true;
        m1492EcrQTnpuWeUzy();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f1626VOXoBRSAa = mode;
        this.f1645LdHgwGPDjtfZsNJM = true;
        m1492EcrQTnpuWeUzy();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1651jtfZsNJMlC;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1651jtfZsNJMlC = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f1630zyhKqkFVO = colorStateList;
        this.f1634ZsNJMlCixm = true;
        m1498ixm();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f1616lCixm = mode;
        this.f1625EcrQTnpuWeU = true;
        m1498ixm();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1655hKqkFVOX || drawable == this.f1651jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m1492EcrQTnpuWeUzy() {
        Drawable drawable = this.f1655hKqkFVOX;
        if (drawable != null) {
            if (this.f1628RSAaY || this.f1645LdHgwGPDjtfZsNJM) {
                Drawable drawableMutate = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
                this.f1655hKqkFVOX = drawableMutate;
                if (this.f1628RSAaY) {
                    DrawableCompat.m4336RSAaYbLdHgwGP(drawableMutate, this.f1641EcrQTnpuWeUz);
                }
                if (this.f1645LdHgwGPDjtfZsNJM) {
                    DrawableCompat.m4334EcrQTnpuWeU(this.f1655hKqkFVOX, this.f1626VOXoBRSAa);
                }
                if (this.f1655hKqkFVOX.isStateful()) {
                    this.f1655hKqkFVOX.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m1493DjtfZs() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f1643YbLdHgw;
            if (string == null) {
                string = getResources().getString(androidx.appcompat.R.string.abc_capital_on);
            }
            ViewCompat.m4968HgwGPDjtf(this, string);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m1494RSAaYb() {
        ObjectAnimator objectAnimator = this.f1615hKqkFVOXoB;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m1495fZsNJMl() {
        setTextOnInternal(this.f1643YbLdHgw);
        setTextOffInternal(this.f1620xb13f1487);
        requestLayout();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Layout m1496lCixm(CharSequence charSequence) {
        TextPaint textPaint = this.f1621Cixm;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m1497qkFVOXoB() {
        if (this.f1619x30d4d93a == null && this.f1654jtfZsNJMl.m1065EcrQTnpuWeUzy() && EmojiCompat.m6066lCixm()) {
            EmojiCompat emojiCompatM6067ixm = EmojiCompat.m6067ixm();
            int iM6086oBRSAaY = emojiCompatM6067ixm.m6086oBRSAaY();
            if (iM6086oBRSAaY == 3 || iM6086oBRSAaY == 0) {
                EmojiCompatInitCallback emojiCompatInitCallback = new EmojiCompatInitCallback(this);
                this.f1619x30d4d93a = emojiCompatInitCallback;
                emojiCompatM6067ixm.m6080ixm(emojiCompatInitCallback);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m1498ixm() {
        Drawable drawable = this.f1651jtfZsNJMlC;
        if (drawable != null) {
            if (this.f1634ZsNJMlCixm || this.f1625EcrQTnpuWeU) {
                Drawable drawableMutate = DrawableCompat.m4345OXoBRSAaYbL(drawable).mutate();
                this.f1651jtfZsNJMlC = drawableMutate;
                if (this.f1634ZsNJMlCixm) {
                    DrawableCompat.m4336RSAaYbLdHgwGP(drawableMutate, this.f1630zyhKqkFVO);
                }
                if (this.f1625EcrQTnpuWeU) {
                    DrawableCompat.m4334EcrQTnpuWeU(this.f1651jtfZsNJMlC, this.f1616lCixm);
                }
                if (this.f1651jtfZsNJMlC.isStateful()) {
                    this.f1651jtfZsNJMlC.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m1499puWeUzyhK(float f, float f2) {
        if (this.f1655hKqkFVOX == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f1655hKqkFVOX.getPadding(this.f1623AaYbLdH);
        int i = this.f1638Cixm;
        int i2 = this.f1637YbLdHgwGPDjtfZsN;
        int i3 = i - i2;
        int i4 = (this.f1618 + thumbOffset) - i2;
        int i5 = this.f1613vIEcrQTnpuWeU + i4;
        Rect rect = this.f1623AaYbLdH;
        return f > ((float) i4) && f < ((float) (((i5 + rect.left) + rect.right) + i2)) && f2 > ((float) i3) && f2 < ((float) (this.f1633SAaYbLdH + i2));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m1500zyhKqkFVOX(boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) f1612oBRSAaYb, z ? 1.0f : 0.0f);
        this.f1615hKqkFVOXoB = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f1615hKqkFVOXoB.setAutoCancel(true);
        this.f1615hKqkFVOXoB.start();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m1501YbLdHgwGPDjtfZsN() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f1620xb13f1487;
            if (string == null) {
                string = getResources().getString(androidx.appcompat.R.string.abc_capital_off);
            }
            ViewCompat.m4968HgwGPDjtf(this, string);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m1502zyhKq(MotionEvent motionEvent) {
        this.f1624zyhKq = 0;
        boolean targetCheckedState = true;
        boolean z = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z) {
            this.f1647ixm.computeCurrentVelocity(1000);
            float xVelocity = this.f1647ixm.getXVelocity();
            if (Math.abs(xVelocity) <= this.f1652Cixm) {
                targetCheckedState = getTargetCheckedState();
            } else if (!ViewUtils.m1630EcrQTnpuWeUzy(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        m1504oBRSAaY(motionEvent);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final CharSequence m1503qkFVOXoBRSAaY(CharSequence charSequence) {
        TransformationMethod transformationMethodM1069jtfZsNJMlC = getEmojiTextViewHelper().m1069jtfZsNJMlC(this.f1617EcrQTnpuW);
        return transformationMethodM1069jtfZsNJMlC != null ? transformationMethodM1069jtfZsNJMlC.getTransformation(charSequence, this) : charSequence;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m1504oBRSAaY(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }
}
