package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.GravityCompat;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.zyhKqkFV;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements MenuHost {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f1693vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final ActionMenuView.OnMenuItemClickListener f1694RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public MenuPresenter.Callback f1695hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public ImageButton f1696lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public ExpandedActionViewMenuPresenter f1697EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final ArrayList f1698;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean f1699x30d4d93a;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f1700xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public OnMenuItemClickListener f1701Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f1702OXoBRS;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public OnBackInvokedCallback f1703AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public RtlSpacingHelper f1704zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public Context f1705EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public TextView f1706VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public ColorStateList f1707LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ImageButton f1708RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f1709XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public CharSequence f1710zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public ToolbarWidgetWrapper f1711kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f1712eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final MenuHostHelper f1713SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public View f1714ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f1715x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f1716OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f1717YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final ArrayList f1718Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f1719sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f1720Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public boolean f1721xm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public TextView f1722EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f1723YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final Runnable f1724qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f1725YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public ArrayList f1726zyhK;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public ImageView f1727LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final int[] f1728MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public CharSequence f1729ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public ActionMenuPresenter f1730JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f1731VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f1732Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Drawable f1733jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public CharSequence f1734Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public ColorStateList f1735tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public OnBackInvokedDispatcher f1736oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public MenuBuilder.Callback f1737jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public ActionMenuView f1738hKqkFVOX;

    public static class Api33Impl {
        private Api33Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static OnBackInvokedCallback m1589EcrQTnpuWeUzy(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: com.dev47apps.obsdroidcam.Im
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m1590RSAaYb(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m1591ixm(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static OnBackInvokedDispatcher m1592zyhKqkFVOX(View view) {
            return view.findOnBackInvokedDispatcher();
        }
    }

    public class ExpandedActionViewMenuPresenter implements MenuPresenter {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public MenuItemImpl f1744EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public MenuBuilder f1745hKqkFVOX;

        public ExpandedActionViewMenuPresenter() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo695EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public boolean mo697RSAaYb() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public boolean mo698fZsNJMl(SubMenuBuilder subMenuBuilder) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo703ixm(boolean z) {
            if (this.f1744EcrQTnpuWeUz != null) {
                MenuBuilder menuBuilder = this.f1745hKqkFVOX;
                if (menuBuilder != null) {
                    int size = menuBuilder.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f1745hKqkFVOX.getItem(i) == this.f1744EcrQTnpuWeUz) {
                            return;
                        }
                    }
                }
                mo711oBRSAaY(this.f1745hKqkFVOX, this.f1744EcrQTnpuWeUz);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo704puWeUzyhK(Context context, MenuBuilder menuBuilder) {
            MenuItemImpl menuItemImpl;
            MenuBuilder menuBuilder2 = this.f1745hKqkFVOX;
            if (menuBuilder2 != null && (menuItemImpl = this.f1744EcrQTnpuWeUz) != null) {
                menuBuilder2.mo799jtfZsNJMlC(menuItemImpl);
            }
            this.f1745hKqkFVOX = menuBuilder;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public boolean mo707jtfZsNJMlC(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            Toolbar.this.m1552lCixm();
            ViewParent parent = Toolbar.this.f1696lCixm.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1696lCixm);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1696lCixm);
            }
            Toolbar.this.f1714ZsNJMlCixm = menuItemImpl.getActionView();
            this.f1744EcrQTnpuWeUz = menuItemImpl;
            ViewParent parent2 = Toolbar.this.f1714ZsNJMlCixm.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1714ZsNJMlCixm);
                }
                LayoutParams layoutParamsGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                layoutParamsGenerateDefaultLayoutParams.f181zyhKqkFVOX = (toolbar4.f1716OXoBRSAa & 112) | 8388611;
                layoutParamsGenerateDefaultLayoutParams.f1767EcrQTnpuWeUzy = 2;
                toolbar4.f1714ZsNJMlCixm.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1714ZsNJMlCixm);
            }
            Toolbar.this.m1565OXoBRSAa();
            Toolbar.this.requestLayout();
            menuItemImpl.m835OXoBRSAaYbL(true);
            KeyEvent.Callback callback = Toolbar.this.f1714ZsNJMlCixm;
            if (callback instanceof CollapsibleActionView) {
                ((CollapsibleActionView) callback).onActionViewExpanded();
            }
            Toolbar.this.m1564x6428a58a();
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public boolean mo711oBRSAaY(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            KeyEvent.Callback callback = Toolbar.this.f1714ZsNJMlCixm;
            if (callback instanceof CollapsibleActionView) {
                ((CollapsibleActionView) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1714ZsNJMlCixm);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1696lCixm);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1714ZsNJMlCixm = null;
            toolbar3.m1545EcrQTnpuWeUzy();
            this.f1744EcrQTnpuWeUz = null;
            Toolbar.this.requestLayout();
            menuItemImpl.m835OXoBRSAaYbL(false);
            Toolbar.this.m1564x6428a58a();
            return true;
        }
    }

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1746EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f1747DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f1748RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f1749fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f1750EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f1751lCixm;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public int f1752lCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int f1753DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f1754RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f1755qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public int f1756ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f1757ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f1758puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1759zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f1760YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f1761zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f1762jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f1763qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f1764OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f1765zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f1766oBRSAaY;

        public void mapProperties(PropertyMapper propertyMapper) {
            this.f1746EcrQTnpuWeUzy = propertyMapper.mapObject("collapseContentDescription", R.attr.collapseContentDescription);
            this.f1757ixm = propertyMapper.mapObject("collapseIcon", R.attr.collapseIcon);
            this.f1748RSAaYb = propertyMapper.mapInt("contentInsetEnd", R.attr.contentInsetEnd);
            this.f1766oBRSAaY = propertyMapper.mapInt("contentInsetEndWithActions", R.attr.contentInsetEndWithActions);
            this.f1762jtfZsNJMlC = propertyMapper.mapInt("contentInsetLeft", R.attr.contentInsetLeft);
            this.f1763qkFVOXoBRSAaY = propertyMapper.mapInt("contentInsetRight", R.attr.contentInsetRight);
            this.f1758puWeUzyhK = propertyMapper.mapInt("contentInsetStart", R.attr.contentInsetStart);
            this.f1751lCixm = propertyMapper.mapInt("contentInsetStartWithNavigation", R.attr.contentInsetStartWithNavigation);
            this.f1749fZsNJMl = propertyMapper.mapObject("logo", R.attr.logo);
            this.f1760YbLdHgwGPDjtfZsN = propertyMapper.mapObject("logoDescription", R.attr.logoDescription);
            this.f1747DjtfZs = propertyMapper.mapObject("menu", R.attr.menu);
            this.f1755qkFVOXoB = propertyMapper.mapObject("navigationContentDescription", R.attr.navigationContentDescription);
            this.f1761zyhKq = propertyMapper.mapObject("navigationIcon", R.attr.navigationIcon);
            this.f1754RSAaYbLdHgwGP = propertyMapper.mapResourceId("popupTheme", R.attr.popupTheme);
            this.f1750EcrQTnpuWeU = propertyMapper.mapObject("subtitle", R.attr.subtitle);
            this.f1765zyhKqkFVOX = propertyMapper.mapObject("title", R.attr.title);
            this.f1764OXoBRSAaYbL = propertyMapper.mapInt("titleMarginBottom", R.attr.titleMarginBottom);
            this.f1753DjtfZsNJMl = propertyMapper.mapInt("titleMarginEnd", R.attr.titleMarginEnd);
            this.f1756ixm = propertyMapper.mapInt("titleMarginStart", R.attr.titleMarginStart);
            this.f1752lCixm = propertyMapper.mapInt("titleMarginTop", R.attr.titleMarginTop);
            this.f1759zyhKqkFVOX = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void readProperties(Toolbar toolbar, PropertyReader propertyReader) {
            if (!this.f1759zyhKqkFVOX) {
                throw zyhKqkFV.m23769zyhKqkFVOX();
            }
            propertyReader.readObject(this.f1746EcrQTnpuWeUzy, toolbar.getCollapseContentDescription());
            propertyReader.readObject(this.f1757ixm, toolbar.getCollapseIcon());
            propertyReader.readInt(this.f1748RSAaYb, toolbar.getContentInsetEnd());
            propertyReader.readInt(this.f1766oBRSAaY, toolbar.getContentInsetEndWithActions());
            propertyReader.readInt(this.f1762jtfZsNJMlC, toolbar.getContentInsetLeft());
            propertyReader.readInt(this.f1763qkFVOXoBRSAaY, toolbar.getContentInsetRight());
            propertyReader.readInt(this.f1758puWeUzyhK, toolbar.getContentInsetStart());
            propertyReader.readInt(this.f1751lCixm, toolbar.getContentInsetStartWithNavigation());
            propertyReader.readObject(this.f1749fZsNJMl, toolbar.getLogo());
            propertyReader.readObject(this.f1760YbLdHgwGPDjtfZsN, toolbar.getLogoDescription());
            propertyReader.readObject(this.f1747DjtfZs, toolbar.getMenu());
            propertyReader.readObject(this.f1755qkFVOXoB, toolbar.getNavigationContentDescription());
            propertyReader.readObject(this.f1761zyhKq, toolbar.getNavigationIcon());
            propertyReader.readResourceId(this.f1754RSAaYbLdHgwGP, toolbar.getPopupTheme());
            propertyReader.readObject(this.f1750EcrQTnpuWeU, toolbar.getSubtitle());
            propertyReader.readObject(this.f1765zyhKqkFVOX, toolbar.getTitle());
            propertyReader.readInt(this.f1764OXoBRSAaYbL, toolbar.getTitleMarginBottom());
            propertyReader.readInt(this.f1753DjtfZsNJMl, toolbar.getTitleMarginEnd());
            propertyReader.readInt(this.f1756ixm, toolbar.getTitleMarginStart());
            propertyReader.readInt(this.f1752lCixm, toolbar.getTitleMarginTop());
        }
    }

    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new SupportMenuInflater(getContext());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1696lCixm;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1696lCixm;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        RtlSpacingHelper rtlSpacingHelper = this.f1704zyhKq;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m1397zyhKqkFVOX();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f1732Cixm;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        RtlSpacingHelper rtlSpacingHelper = this.f1704zyhKq;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m1394EcrQTnpuWeUzy();
        }
        return 0;
    }

    public int getContentInsetRight() {
        RtlSpacingHelper rtlSpacingHelper = this.f1704zyhKq;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m1396ixm();
        }
        return 0;
    }

    public int getContentInsetStart() {
        RtlSpacingHelper rtlSpacingHelper = this.f1704zyhKq;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m1395RSAaYb();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f1717YbLdHgwGPDjtfZsN;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuBuilder menuBuilderM946OXoBRS;
        ActionMenuView actionMenuView = this.f1738hKqkFVOX;
        return (actionMenuView == null || (menuBuilderM946OXoBRS = actionMenuView.m946OXoBRS()) == null || !menuBuilderM946OXoBRS.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f1732Cixm, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1717YbLdHgwGPDjtfZsN, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1727LdHgwGPDjtfZsNJM;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1727LdHgwGPDjtfZsNJM;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m1546DjtfZs();
        return this.f1738hKqkFVOX.getMenu();
    }

    public View getNavButtonView() {
        return this.f1708RSAaY;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1708RSAaY;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1708RSAaY;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f1730JMlC;
    }

    public Drawable getOverflowIcon() {
        m1546DjtfZs();
        return this.f1738hKqkFVOX.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f1705EcrQTnpuWeU;
    }

    public int getPopupTheme() {
        return this.f1720Cixm;
    }

    public CharSequence getSubtitle() {
        return this.f1734Cixm;
    }

    public final TextView getSubtitleTextView() {
        return this.f1706VOXoBRSAa;
    }

    public CharSequence getTitle() {
        return this.f1729ixm;
    }

    public int getTitleMarginBottom() {
        return this.f1719sNJMlCixm;
    }

    public int getTitleMarginEnd() {
        return this.f1700xb13f1487;
    }

    public int getTitleMarginStart() {
        return this.f1702OXoBRS;
    }

    public int getTitleMarginTop() {
        return this.f1731VOXoBRSAaYb;
    }

    public final TextView getTitleTextView() {
        return this.f1722EcrQTnpuWeUz;
    }

    public DecorToolbar getWrapper() {
        if (this.f1711kFVOXoBRSAaY == null) {
            this.f1711kFVOXoBRSAaY = new ToolbarWidgetWrapper(this, true);
        }
        return this.f1711kFVOXoBRSAaY;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m1564x6428a58a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1724qkFVOXoB);
        m1564x6428a58a();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1693vIEcrQTnpuWeU = false;
        }
        if (!this.f1693vIEcrQTnpuWeU) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1693vIEcrQTnpuWeU = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1693vIEcrQTnpuWeU = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:102:0x0283  */
    /* JADX WARN: Code duplicated, block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x025e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iM1547lCixm;
        int iM1561ZsNJMlCixm;
        int iMax;
        int iMin;
        boolean zM1566YbLdHgwGPDjtfZsN;
        boolean zM1566YbLdHgwGPDjtfZsN2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iMax2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int size;
        int iM1547lCixm2;
        int i20;
        int size2;
        int i21;
        int i22;
        int i23;
        int size3;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i24 = width - paddingRight;
        int[] iArr = this.f1728MlCixm;
        iArr[1] = 0;
        iArr[0] = 0;
        int iM4950VOXoBRSAa = ViewCompat.m4950VOXoBRSAa(this);
        int iMin2 = iM4950VOXoBRSAa >= 0 ? Math.min(iM4950VOXoBRSAa, i4 - i2) : 0;
        if (m1566YbLdHgwGPDjtfZsN(this.f1708RSAaY)) {
            if (z3) {
                iM1561ZsNJMlCixm = m1561ZsNJMlCixm(this.f1708RSAaY, i24, iArr, iMin2);
                iM1547lCixm = paddingLeft;
            } else {
                iM1547lCixm = m1547lCixm(this.f1708RSAaY, paddingLeft, iArr, iMin2);
            }
            if (m1566YbLdHgwGPDjtfZsN(this.f1696lCixm)) {
                if (z3) {
                    iM1561ZsNJMlCixm = m1561ZsNJMlCixm(this.f1696lCixm, iM1561ZsNJMlCixm, iArr, iMin2);
                } else {
                    iM1547lCixm = m1547lCixm(this.f1696lCixm, iM1547lCixm, iArr, iMin2);
                }
            }
            if (m1566YbLdHgwGPDjtfZsN(this.f1738hKqkFVOX)) {
                if (z3) {
                    iM1547lCixm = m1547lCixm(this.f1738hKqkFVOX, iM1547lCixm, iArr, iMin2);
                } else {
                    iM1561ZsNJMlCixm = m1561ZsNJMlCixm(this.f1738hKqkFVOX, iM1561ZsNJMlCixm, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM1547lCixm);
            iArr[1] = Math.max(0, currentContentInsetRight - (i24 - iM1561ZsNJMlCixm));
            iMax = Math.max(iM1547lCixm, currentContentInsetLeft);
            iMin = Math.min(iM1561ZsNJMlCixm, i24 - currentContentInsetRight);
            if (m1566YbLdHgwGPDjtfZsN(this.f1714ZsNJMlCixm)) {
                if (z3) {
                    iMin = m1561ZsNJMlCixm(this.f1714ZsNJMlCixm, iMin, iArr, iMin2);
                } else {
                    iMax = m1547lCixm(this.f1714ZsNJMlCixm, iMax, iArr, iMin2);
                }
            }
            if (m1566YbLdHgwGPDjtfZsN(this.f1727LdHgwGPDjtfZsNJM)) {
                if (z3) {
                    iMin = m1561ZsNJMlCixm(this.f1727LdHgwGPDjtfZsNJM, iMin, iArr, iMin2);
                } else {
                    iMax = m1547lCixm(this.f1727LdHgwGPDjtfZsNJM, iMax, iArr, iMin2);
                }
            }
            zM1566YbLdHgwGPDjtfZsN = m1566YbLdHgwGPDjtfZsN(this.f1722EcrQTnpuWeUz);
            zM1566YbLdHgwGPDjtfZsN2 = m1566YbLdHgwGPDjtfZsN(this.f1706VOXoBRSAa);
            if (zM1566YbLdHgwGPDjtfZsN) {
                LayoutParams layoutParams3 = (LayoutParams) this.f1722EcrQTnpuWeUz.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin + this.f1722EcrQTnpuWeUz.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zM1566YbLdHgwGPDjtfZsN2) {
                LayoutParams layoutParams4 = (LayoutParams) this.f1706VOXoBRSAa.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + this.f1706VOXoBRSAa.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
            }
            if (!zM1566YbLdHgwGPDjtfZsN || zM1566YbLdHgwGPDjtfZsN2) {
                if (zM1566YbLdHgwGPDjtfZsN) {
                    textView = this.f1722EcrQTnpuWeUz;
                } else {
                    textView = this.f1706VOXoBRSAa;
                }
                if (zM1566YbLdHgwGPDjtfZsN2) {
                    textView2 = this.f1706VOXoBRSAa;
                } else {
                    textView2 = this.f1722EcrQTnpuWeUz;
                }
                layoutParams = (LayoutParams) textView.getLayoutParams();
                layoutParams2 = (LayoutParams) textView2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zM1566YbLdHgwGPDjtfZsN && this.f1722EcrQTnpuWeUz.getMeasuredWidth() > 0) || (zM1566YbLdHgwGPDjtfZsN2 && this.f1706VOXoBRSAa.getMeasuredWidth() > 0);
                i6 = this.f1715x6428a58a & 112;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.f1731VOXoBRSAaYb;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i15 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i16 = this.f1731VOXoBRSAaYb;
                    if (iMax2 < i15 + i16) {
                        iMax2 = i15 + i16;
                    } else {
                        i17 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i18 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        i19 = this.f1719sNJMlCixm;
                        if (i17 < i18 + i19) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i19) - i17));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - this.f1719sNJMlCixm) - i5;
                }
                if (z3) {
                    if (z2) {
                        i12 = this.f1702OXoBRS;
                    } else {
                        i12 = 0;
                    }
                    int i25 = i12 - iArr[1];
                    iMin -= Math.max(0, i25);
                    iArr[1] = Math.max(0, -i25);
                    if (zM1566YbLdHgwGPDjtfZsN) {
                        LayoutParams layoutParams5 = (LayoutParams) this.f1722EcrQTnpuWeUz.getLayoutParams();
                        int measuredWidth = iMin - this.f1722EcrQTnpuWeUz.getMeasuredWidth();
                        int measuredHeight2 = this.f1722EcrQTnpuWeUz.getMeasuredHeight() + paddingTop;
                        this.f1722EcrQTnpuWeUz.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i13 = measuredWidth - this.f1700xb13f1487;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin;
                    } else {
                        i13 = iMin;
                    }
                    if (zM1566YbLdHgwGPDjtfZsN2) {
                        int i26 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f1706VOXoBRSAa.getLayoutParams())).topMargin;
                        this.f1706VOXoBRSAa.layout(iMin - this.f1706VOXoBRSAa.getMeasuredWidth(), i26, iMin, this.f1706VOXoBRSAa.getMeasuredHeight() + i26);
                        i14 = iMin - this.f1700xb13f1487;
                    } else {
                        i14 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i13, i14);
                    }
                    iMax = i7;
                    i9 = 0;
                } else {
                    if (z2) {
                        i8 = this.f1702OXoBRS;
                    } else {
                        i8 = 0;
                    }
                    i9 = 0;
                    int i27 = i8 - iArr[0];
                    iMax = i7 + Math.max(0, i27);
                    iArr[0] = Math.max(0, -i27);
                    if (zM1566YbLdHgwGPDjtfZsN) {
                        LayoutParams layoutParams6 = (LayoutParams) this.f1722EcrQTnpuWeUz.getLayoutParams();
                        int measuredWidth2 = this.f1722EcrQTnpuWeUz.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f1722EcrQTnpuWeUz.getMeasuredHeight() + paddingTop;
                        this.f1722EcrQTnpuWeUz.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i10 = measuredWidth2 + this.f1700xb13f1487;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin;
                    } else {
                        i10 = iMax;
                    }
                    if (zM1566YbLdHgwGPDjtfZsN2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f1706VOXoBRSAa.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f1706VOXoBRSAa.getMeasuredWidth() + iMax;
                        this.f1706VOXoBRSAa.layout(iMax, i28, measuredWidth3, this.f1706VOXoBRSAa.getMeasuredHeight() + i28);
                        i11 = measuredWidth3 + this.f1700xb13f1487;
                    } else {
                        i11 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i10, i11);
                    }
                }
            } else {
                i9 = 0;
            }
            m1572ixm(this.f1698, 3);
            size = this.f1698.size();
            iM1547lCixm2 = iMax;
            for (i20 = i9; i20 < size; i20++) {
                iM1547lCixm2 = m1547lCixm((View) this.f1698.get(i20), iM1547lCixm2, iArr, iMin2);
            }
            m1572ixm(this.f1698, 5);
            size2 = this.f1698.size();
            for (i21 = i9; i21 < size2; i21++) {
                iMin = m1561ZsNJMlCixm((View) this.f1698.get(i21), iMin, iArr, iMin2);
            }
            m1572ixm(this.f1698, 1);
            int iM1579AaYbLdHgwGPDjtfZ = m1579AaYbLdHgwGPDjtfZ(this.f1698, iArr);
            i22 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM1579AaYbLdHgwGPDjtfZ / 2);
            i23 = iM1579AaYbLdHgwGPDjtfZ + i22;
            if (i22 >= iM1547lCixm2) {
                if (i23 > iMin) {
                    iM1547lCixm2 = i22 - (i23 - iMin);
                } else {
                    iM1547lCixm2 = i22;
                }
            }
            size3 = this.f1698.size();
            while (i9 < size3) {
                iM1547lCixm2 = m1547lCixm((View) this.f1698.get(i9), iM1547lCixm2, iArr, iMin2);
                i9++;
            }
            this.f1698.clear();
        }
        iM1547lCixm = paddingLeft;
        iM1561ZsNJMlCixm = i24;
        if (m1566YbLdHgwGPDjtfZsN(this.f1696lCixm)) {
            if (z3) {
                iM1561ZsNJMlCixm = m1561ZsNJMlCixm(this.f1696lCixm, iM1561ZsNJMlCixm, iArr, iMin2);
            } else {
                iM1547lCixm = m1547lCixm(this.f1696lCixm, iM1547lCixm, iArr, iMin2);
            }
        }
        if (m1566YbLdHgwGPDjtfZsN(this.f1738hKqkFVOX)) {
            if (z3) {
                iM1547lCixm = m1547lCixm(this.f1738hKqkFVOX, iM1547lCixm, iArr, iMin2);
            } else {
                iM1561ZsNJMlCixm = m1561ZsNJMlCixm(this.f1738hKqkFVOX, iM1561ZsNJMlCixm, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM1547lCixm);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i24 - iM1561ZsNJMlCixm));
        iMax = Math.max(iM1547lCixm, currentContentInsetLeft2);
        iMin = Math.min(iM1561ZsNJMlCixm, i24 - currentContentInsetRight2);
        if (m1566YbLdHgwGPDjtfZsN(this.f1714ZsNJMlCixm)) {
            if (z3) {
                iMin = m1561ZsNJMlCixm(this.f1714ZsNJMlCixm, iMin, iArr, iMin2);
            } else {
                iMax = m1547lCixm(this.f1714ZsNJMlCixm, iMax, iArr, iMin2);
            }
        }
        if (m1566YbLdHgwGPDjtfZsN(this.f1727LdHgwGPDjtfZsNJM)) {
            if (z3) {
                iMin = m1561ZsNJMlCixm(this.f1727LdHgwGPDjtfZsNJM, iMin, iArr, iMin2);
            } else {
                iMax = m1547lCixm(this.f1727LdHgwGPDjtfZsNJM, iMax, iArr, iMin2);
            }
        }
        zM1566YbLdHgwGPDjtfZsN = m1566YbLdHgwGPDjtfZsN(this.f1722EcrQTnpuWeUz);
        zM1566YbLdHgwGPDjtfZsN2 = m1566YbLdHgwGPDjtfZsN(this.f1706VOXoBRSAa);
        if (zM1566YbLdHgwGPDjtfZsN) {
            LayoutParams layoutParams7 = (LayoutParams) this.f1722EcrQTnpuWeUz.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin + ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin + this.f1722EcrQTnpuWeUz.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zM1566YbLdHgwGPDjtfZsN2) {
            LayoutParams layoutParams8 = (LayoutParams) this.f1706VOXoBRSAa.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin + this.f1706VOXoBRSAa.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams8).bottomMargin;
        }
        if (zM1566YbLdHgwGPDjtfZsN) {
            if (zM1566YbLdHgwGPDjtfZsN) {
                textView = this.f1722EcrQTnpuWeUz;
            } else {
                textView = this.f1706VOXoBRSAa;
            }
            if (zM1566YbLdHgwGPDjtfZsN2) {
                textView2 = this.f1706VOXoBRSAa;
            } else {
                textView2 = this.f1722EcrQTnpuWeUz;
            }
            layoutParams = (LayoutParams) textView.getLayoutParams();
            layoutParams2 = (LayoutParams) textView2.getLayoutParams();
            i5 = measuredHeight;
            if (zM1566YbLdHgwGPDjtfZsN) {
            }
            i6 = this.f1715x6428a58a & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.f1731VOXoBRSAaYb;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i15 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                i16 = this.f1731VOXoBRSAaYb;
                if (iMax2 < i15 + i16) {
                    iMax2 = i15 + i16;
                } else {
                    i17 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i18 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    i19 = this.f1719sNJMlCixm;
                    if (i17 < i18 + i19) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i19) - i17));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - this.f1719sNJMlCixm) - i5;
            }
            if (z3) {
                if (z2) {
                    i12 = this.f1702OXoBRS;
                } else {
                    i12 = 0;
                }
                int i29 = i12 - iArr[1];
                iMin -= Math.max(0, i29);
                iArr[1] = Math.max(0, -i29);
                if (zM1566YbLdHgwGPDjtfZsN) {
                    LayoutParams layoutParams9 = (LayoutParams) this.f1722EcrQTnpuWeUz.getLayoutParams();
                    int measuredWidth4 = iMin - this.f1722EcrQTnpuWeUz.getMeasuredWidth();
                    int measuredHeight4 = this.f1722EcrQTnpuWeUz.getMeasuredHeight() + paddingTop;
                    this.f1722EcrQTnpuWeUz.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i13 = measuredWidth4 - this.f1700xb13f1487;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin;
                } else {
                    i13 = iMin;
                }
                if (zM1566YbLdHgwGPDjtfZsN2) {
                    int i210 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f1706VOXoBRSAa.getLayoutParams())).topMargin;
                    this.f1706VOXoBRSAa.layout(iMin - this.f1706VOXoBRSAa.getMeasuredWidth(), i210, iMin, this.f1706VOXoBRSAa.getMeasuredHeight() + i210);
                    i14 = iMin - this.f1700xb13f1487;
                } else {
                    i14 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i13, i14);
                }
                iMax = i7;
                i9 = 0;
            } else {
                if (z2) {
                    i8 = this.f1702OXoBRS;
                } else {
                    i8 = 0;
                }
                i9 = 0;
                int i211 = i8 - iArr[0];
                iMax = i7 + Math.max(0, i211);
                iArr[0] = Math.max(0, -i211);
                if (zM1566YbLdHgwGPDjtfZsN) {
                    LayoutParams layoutParams10 = (LayoutParams) this.f1722EcrQTnpuWeUz.getLayoutParams();
                    int measuredWidth5 = this.f1722EcrQTnpuWeUz.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f1722EcrQTnpuWeUz.getMeasuredHeight() + paddingTop;
                    this.f1722EcrQTnpuWeUz.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i10 = measuredWidth5 + this.f1700xb13f1487;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) layoutParams10).bottomMargin;
                } else {
                    i10 = iMax;
                }
                if (zM1566YbLdHgwGPDjtfZsN2) {
                    int i212 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f1706VOXoBRSAa.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f1706VOXoBRSAa.getMeasuredWidth() + iMax;
                    this.f1706VOXoBRSAa.layout(iMax, i212, measuredWidth6, this.f1706VOXoBRSAa.getMeasuredHeight() + i212);
                    i11 = measuredWidth6 + this.f1700xb13f1487;
                } else {
                    i11 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i10, i11);
                }
            }
        } else {
            if (zM1566YbLdHgwGPDjtfZsN) {
                textView = this.f1722EcrQTnpuWeUz;
            } else {
                textView = this.f1706VOXoBRSAa;
            }
            if (zM1566YbLdHgwGPDjtfZsN2) {
                textView2 = this.f1706VOXoBRSAa;
            } else {
                textView2 = this.f1722EcrQTnpuWeUz;
            }
            layoutParams = (LayoutParams) textView.getLayoutParams();
            layoutParams2 = (LayoutParams) textView2.getLayoutParams();
            i5 = measuredHeight;
            if (zM1566YbLdHgwGPDjtfZsN) {
            }
            i6 = this.f1715x6428a58a & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.f1731VOXoBRSAaYb;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i15 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                i16 = this.f1731VOXoBRSAaYb;
                if (iMax2 < i15 + i16) {
                    iMax2 = i15 + i16;
                } else {
                    i17 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i18 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    i19 = this.f1719sNJMlCixm;
                    if (i17 < i18 + i19) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i19) - i17));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - this.f1719sNJMlCixm) - i5;
            }
            if (z3) {
                if (z2) {
                    i12 = this.f1702OXoBRS;
                } else {
                    i12 = 0;
                }
                int i213 = i12 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zM1566YbLdHgwGPDjtfZsN) {
                    LayoutParams layoutParams11 = (LayoutParams) this.f1722EcrQTnpuWeUz.getLayoutParams();
                    int measuredWidth7 = iMin - this.f1722EcrQTnpuWeUz.getMeasuredWidth();
                    int measuredHeight6 = this.f1722EcrQTnpuWeUz.getMeasuredHeight() + paddingTop;
                    this.f1722EcrQTnpuWeUz.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i13 = measuredWidth7 - this.f1700xb13f1487;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) layoutParams11).bottomMargin;
                } else {
                    i13 = iMin;
                }
                if (zM1566YbLdHgwGPDjtfZsN2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f1706VOXoBRSAa.getLayoutParams())).topMargin;
                    this.f1706VOXoBRSAa.layout(iMin - this.f1706VOXoBRSAa.getMeasuredWidth(), i214, iMin, this.f1706VOXoBRSAa.getMeasuredHeight() + i214);
                    i14 = iMin - this.f1700xb13f1487;
                } else {
                    i14 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i13, i14);
                }
                iMax = i7;
                i9 = 0;
            } else {
                if (z2) {
                    i8 = this.f1702OXoBRS;
                } else {
                    i8 = 0;
                }
                i9 = 0;
                int i215 = i8 - iArr[0];
                iMax = i7 + Math.max(0, i215);
                iArr[0] = Math.max(0, -i215);
                if (zM1566YbLdHgwGPDjtfZsN) {
                    LayoutParams layoutParams12 = (LayoutParams) this.f1722EcrQTnpuWeUz.getLayoutParams();
                    int measuredWidth8 = this.f1722EcrQTnpuWeUz.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f1722EcrQTnpuWeUz.getMeasuredHeight() + paddingTop;
                    this.f1722EcrQTnpuWeUz.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i10 = measuredWidth8 + this.f1700xb13f1487;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin;
                } else {
                    i10 = iMax;
                }
                if (zM1566YbLdHgwGPDjtfZsN2) {
                    int i216 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f1706VOXoBRSAa.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f1706VOXoBRSAa.getMeasuredWidth() + iMax;
                    this.f1706VOXoBRSAa.layout(iMax, i216, measuredWidth9, this.f1706VOXoBRSAa.getMeasuredHeight() + i216);
                    i11 = measuredWidth9 + this.f1700xb13f1487;
                } else {
                    i11 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i10, i11);
                }
            }
        }
        m1572ixm(this.f1698, 3);
        size = this.f1698.size();
        iM1547lCixm2 = iMax;
        while (i20 < size) {
            iM1547lCixm2 = m1547lCixm((View) this.f1698.get(i20), iM1547lCixm2, iArr, iMin2);
        }
        m1572ixm(this.f1698, 5);
        size2 = this.f1698.size();
        while (i21 < size2) {
            iMin = m1561ZsNJMlCixm((View) this.f1698.get(i21), iMin, iArr, iMin2);
        }
        m1572ixm(this.f1698, 1);
        int iM1579AaYbLdHgwGPDjtfZ2 = m1579AaYbLdHgwGPDjtfZ(this.f1698, iArr);
        i22 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM1579AaYbLdHgwGPDjtfZ2 / 2);
        i23 = iM1579AaYbLdHgwGPDjtfZ2 + i22;
        if (i22 >= iM1547lCixm2) {
            if (i23 > iMin) {
                iM1547lCixm2 = i22 - (i23 - iMin);
            } else {
                iM1547lCixm2 = i22;
            }
        }
        size3 = this.f1698.size();
        while (i9 < size3) {
            iM1547lCixm2 = m1547lCixm((View) this.f1698.get(i9), iM1547lCixm2, iArr, iMin2);
            i9++;
        }
        this.f1698.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f1728MlCixm;
        boolean zM1630EcrQTnpuWeUzy = ViewUtils.m1630EcrQTnpuWeUzy(this);
        int i3 = !zM1630EcrQTnpuWeUzy ? 1 : 0;
        if (m1566YbLdHgwGPDjtfZsN(this.f1708RSAaY)) {
            m1570Cixm(this.f1708RSAaY, i, 0, i2, 0, this.f1725YbLdHgw);
            measuredWidth = this.f1708RSAaY.getMeasuredWidth() + m1559lCixm(this.f1708RSAaY);
            iMax = Math.max(0, this.f1708RSAaY.getMeasuredHeight() + m1562sNJMlCixm(this.f1708RSAaY));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1708RSAaY.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m1566YbLdHgwGPDjtfZsN(this.f1696lCixm)) {
            m1570Cixm(this.f1696lCixm, i, 0, i2, 0, this.f1725YbLdHgw);
            measuredWidth = this.f1696lCixm.getMeasuredWidth() + m1559lCixm(this.f1696lCixm);
            iMax = Math.max(iMax, this.f1696lCixm.getMeasuredHeight() + m1562sNJMlCixm(this.f1696lCixm));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1696lCixm.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zM1630EcrQTnpuWeUzy ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (m1566YbLdHgwGPDjtfZsN(this.f1738hKqkFVOX)) {
            m1570Cixm(this.f1738hKqkFVOX, i, iMax3, i2, 0, this.f1725YbLdHgw);
            measuredWidth2 = this.f1738hKqkFVOX.getMeasuredWidth() + m1559lCixm(this.f1738hKqkFVOX);
            iMax = Math.max(iMax, this.f1738hKqkFVOX.getMeasuredHeight() + m1562sNJMlCixm(this.f1738hKqkFVOX));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1738hKqkFVOX.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i3] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (m1566YbLdHgwGPDjtfZsN(this.f1714ZsNJMlCixm)) {
            iArr = iArr2;
            iMax4 += m1554EcrQTnpuWeU(this.f1714ZsNJMlCixm, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.f1714ZsNJMlCixm.getMeasuredHeight() + m1562sNJMlCixm(this.f1714ZsNJMlCixm));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1714ZsNJMlCixm.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (m1566YbLdHgwGPDjtfZsN(this.f1727LdHgwGPDjtfZsNJM)) {
            iMax4 += m1554EcrQTnpuWeU(this.f1727LdHgwGPDjtfZsNJM, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.f1727LdHgwGPDjtfZsNJM.getMeasuredHeight() + m1562sNJMlCixm(this.f1727LdHgwGPDjtfZsNJM));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1727LdHgwGPDjtfZsNJM.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((LayoutParams) childAt.getLayoutParams()).f1767EcrQTnpuWeUzy == 0 && m1566YbLdHgwGPDjtfZsN(childAt)) {
                iMax4 += m1554EcrQTnpuWeU(childAt, i, iMax4, i2, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + m1562sNJMlCixm(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i5 = iMax4;
        int i6 = this.f1731VOXoBRSAaYb + this.f1719sNJMlCixm;
        int i7 = this.f1702OXoBRS + this.f1700xb13f1487;
        if (m1566YbLdHgwGPDjtfZsN(this.f1722EcrQTnpuWeUz)) {
            m1554EcrQTnpuWeU(this.f1722EcrQTnpuWeUz, i, i5 + i7, i2, i6, iArr);
            int measuredWidth3 = this.f1722EcrQTnpuWeUz.getMeasuredWidth() + m1559lCixm(this.f1722EcrQTnpuWeUz);
            int measuredHeight2 = this.f1722EcrQTnpuWeUz.getMeasuredHeight() + m1562sNJMlCixm(this.f1722EcrQTnpuWeUz);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1722EcrQTnpuWeUz.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (m1566YbLdHgwGPDjtfZsN(this.f1706VOXoBRSAa)) {
            iMax2 = Math.max(iMax2, m1554EcrQTnpuWeU(this.f1706VOXoBRSAa, i, i5 + i7, i2, i6 + measuredHeight, iArr));
            measuredHeight += this.f1706VOXoBRSAa.getMeasuredHeight() + m1562sNJMlCixm(this.f1706VOXoBRSAa);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1706VOXoBRSAa.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i5 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2), m1553zyhKq() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m5711zyhKqkFVOX());
        ActionMenuView actionMenuView = this.f1738hKqkFVOX;
        MenuBuilder menuBuilderM946OXoBRS = actionMenuView != null ? actionMenuView.m946OXoBRS() : null;
        int i = savedState.f1768VOXoBRSAa;
        if (i != 0 && this.f1697EcrQTnpuW != null && menuBuilderM946OXoBRS != null && (menuItemFindItem = menuBuilderM946OXoBRS.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f1769RSAaY) {
            m1560eUzyhK();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        m1548fZsNJMl();
        this.f1704zyhKq.m1398jtfZsNJMlC(i == 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        MenuItemImpl menuItemImpl;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f1697EcrQTnpuW;
        if (expandedActionViewMenuPresenter != null && (menuItemImpl = expandedActionViewMenuPresenter.f1744EcrQTnpuWeUz) != null) {
            savedState.f1768VOXoBRSAa = menuItemImpl.getItemId();
        }
        savedState.f1769RSAaY = m1558zyhKqkFVO();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1723YbLdHgwG = false;
        }
        if (!this.f1723YbLdHgwG) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1723YbLdHgwG = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1723YbLdHgwG = false;
        }
        return true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.f1721xm != z) {
            this.f1721xm = z;
            m1564x6428a58a();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }

    public void setCollapsible(boolean z) {
        this.f1699x30d4d93a = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i != this.f1732Cixm) {
            this.f1732Cixm = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
        if (i != this.f1717YbLdHgwGPDjtfZsN) {
            this.f1717YbLdHgwGPDjtfZsN = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m1578zyhKq();
        this.f1708RSAaY.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.f1701Cixm = onMenuItemClickListener;
    }

    public void setOverflowIcon(Drawable drawable) {
        m1546DjtfZs();
        this.f1738hKqkFVOX.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f1720Cixm != i) {
            this.f1720Cixm = i;
            if (i == 0) {
                this.f1705EcrQTnpuWeU = getContext();
            } else {
                this.f1705EcrQTnpuWeU = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.f1719sNJMlCixm = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f1700xb13f1487 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f1702OXoBRS = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f1731VOXoBRSAaYb = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m1545EcrQTnpuWeUzy() {
        for (int size = this.f1718Cixm.size() - 1; size >= 0; size--) {
            addView((View) this.f1718Cixm.get(size));
        }
        this.f1718Cixm.clear();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m1546DjtfZs() {
        m1568qkFVOXoB();
        if (this.f1738hKqkFVOX.m946OXoBRS() == null) {
            MenuBuilder menuBuilder = (MenuBuilder) this.f1738hKqkFVOX.getMenu();
            if (this.f1697EcrQTnpuW == null) {
                this.f1697EcrQTnpuW = new ExpandedActionViewMenuPresenter();
            }
            this.f1738hKqkFVOX.setExpandedActionViewsExclusive(true);
            menuBuilder.m788ixm(this.f1697EcrQTnpuW, this.f1705EcrQTnpuWeU);
            m1564x6428a58a();
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int m1547lCixm(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int iM1563DjtfZsNJMl = m1563DjtfZsNJMl(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM1563DjtfZsNJMl, iMax + measuredWidth, view.getMeasuredHeight() + iM1563DjtfZsNJMl);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // androidx.core.view.MenuHost
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo12RSAaYb(MenuProvider menuProvider) {
        this.f1713SAaYbLdH.m4848jtfZsNJMlC(menuProvider);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m1548fZsNJMl() {
        if (this.f1704zyhKq == null) {
            this.f1704zyhKq = new RtlSpacingHelper();
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void m1549xb13f1487(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f1695hKqkFVOXoB = callback;
        this.f1737jtfZsNJMl = callback2;
        ActionMenuView actionMenuView = this.f1738hKqkFVOX;
        if (actionMenuView != null) {
            actionMenuView.m945xb13f1487(callback, callback2);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m1551OXoBRS(MenuBuilder menuBuilder, ActionMenuPresenter actionMenuPresenter) {
        if (menuBuilder == null && this.f1738hKqkFVOX == null) {
            return;
        }
        m1568qkFVOXoB();
        MenuBuilder menuBuilderM946OXoBRS = this.f1738hKqkFVOX.m946OXoBRS();
        if (menuBuilderM946OXoBRS == menuBuilder) {
            return;
        }
        if (menuBuilderM946OXoBRS != null) {
            menuBuilderM946OXoBRS.m805VOXoBRSAaYb(this.f1730JMlC);
            menuBuilderM946OXoBRS.m805VOXoBRSAaYb(this.f1697EcrQTnpuW);
        }
        if (this.f1697EcrQTnpuW == null) {
            this.f1697EcrQTnpuW = new ExpandedActionViewMenuPresenter();
        }
        actionMenuPresenter.m926EcrQTnpuWeU(true);
        if (menuBuilder != null) {
            menuBuilder.m788ixm(actionMenuPresenter, this.f1705EcrQTnpuWeU);
            menuBuilder.m788ixm(this.f1697EcrQTnpuW, this.f1705EcrQTnpuWeU);
        } else {
            actionMenuPresenter.mo704puWeUzyhK(this.f1705EcrQTnpuWeU, null);
            this.f1697EcrQTnpuW.mo704puWeUzyhK(this.f1705EcrQTnpuWeU, null);
            actionMenuPresenter.mo703ixm(true);
            this.f1697EcrQTnpuW.mo703ixm(true);
        }
        this.f1738hKqkFVOX.setPopupTheme(this.f1720Cixm);
        this.f1738hKqkFVOX.setPresenter(actionMenuPresenter);
        this.f1730JMlC = actionMenuPresenter;
        m1564x6428a58a();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m1552lCixm() {
        if (this.f1696lCixm == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f1696lCixm = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f1733jtfZsNJMlC);
            this.f1696lCixm.setContentDescription(this.f1710zyhKqkFVO);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f181zyhKqkFVOX = (this.f1716OXoBRSAa & 112) | 8388611;
            layoutParamsGenerateDefaultLayoutParams.f1767EcrQTnpuWeUzy = 2;
            this.f1696lCixm.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.f1696lCixm.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.Toolbar.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Toolbar.this.m1581qkFVOXoBRSAaY();
                }
            });
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean m1553zyhKq() {
        if (!this.f1699x30d4d93a) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m1566YbLdHgwGPDjtfZsN(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final int m1554EcrQTnpuWeU(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m1555VOXoBRSAa(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m1556RSAaY() {
        ArrayList arrayList = this.f1726zyhK;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        m1557XoBRSAaYbLdHgw();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m1557XoBRSAaYbLdHgw() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f1713SAaYbLdH.m4844EcrQTnpuWeUzy(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f1726zyhK = currentMenuItems2;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean m1558zyhKqkFVO() {
        ActionMenuView actionMenuView = this.f1738hKqkFVOX;
        return actionMenuView != null && actionMenuView.m949XoBRSAaYbLdHgw();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int m1559lCixm(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m1560eUzyhK() {
        removeCallbacks(this.f1724qkFVOXoB);
        post(this.f1724qkFVOXoB);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final int m1561ZsNJMlCixm(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iM1563DjtfZsNJMl = m1563DjtfZsNJMl(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM1563DjtfZsNJMl, iMax, view.getMeasuredHeight() + iM1563DjtfZsNJMl);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final int m1562sNJMlCixm(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final int m1563DjtfZsNJMl(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int iM1571ixm = m1571ixm(layoutParams.f181zyhKqkFVOX);
        if (iM1571ixm == 48) {
            return getPaddingTop() - i2;
        }
        if (iM1571ixm == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i3) {
            iMax = i3;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i4 < i5) {
                iMax = Math.max(0, iMax - (i5 - i4));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m1564x6428a58a() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM1592zyhKqkFVOX = Api33Impl.m1592zyhKqkFVOX(this);
            boolean z = m1588hKqkFVOX() && onBackInvokedDispatcherM1592zyhKqkFVOX != null && isAttachedToWindow() && this.f1721xm;
            if (z && this.f1736oBRSAaYb == null) {
                if (this.f1703AaYbLdH == null) {
                    this.f1703AaYbLdH = Api33Impl.m1589EcrQTnpuWeUzy(new Runnable() { // from class: com.dev47apps.obsdroidcam.Gm
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f16942hKqkFVOX.m1581qkFVOXoBRSAaY();
                        }
                    });
                }
                Api33Impl.m1591ixm(onBackInvokedDispatcherM1592zyhKqkFVOX, this.f1703AaYbLdH);
                this.f1736oBRSAaYb = onBackInvokedDispatcherM1592zyhKqkFVOX;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.f1736oBRSAaYb) == null) {
                return;
            }
            Api33Impl.m1590RSAaYb(onBackInvokedDispatcher, this.f1703AaYbLdH);
            this.f1736oBRSAaYb = null;
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m1565OXoBRSAa() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((LayoutParams) childAt.getLayoutParams()).f1767EcrQTnpuWeUzy != 2 && childAt != this.f1738hKqkFVOX) {
                removeViewAt(childCount);
                this.f1718Cixm.add(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m1566YbLdHgwGPDjtfZsN(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m1568qkFVOXoB() {
        if (this.f1738hKqkFVOX == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1738hKqkFVOX = actionMenuView;
            actionMenuView.setPopupTheme(this.f1720Cixm);
            this.f1738hKqkFVOX.setOnMenuItemClickListener(this.f1694RSAaYbLdHg);
            this.f1738hKqkFVOX.m945xb13f1487(this.f1695hKqkFVOXoB, new MenuBuilder.Callback() { // from class: androidx.appcompat.widget.Toolbar.3
                @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public void mo355EcrQTnpuWeUzy(MenuBuilder menuBuilder) {
                    if (!Toolbar.this.f1738hKqkFVOX.m949XoBRSAaYbLdHgw()) {
                        Toolbar.this.f1713SAaYbLdH.m4849oBRSAaY(menuBuilder);
                    }
                    MenuBuilder.Callback callback = Toolbar.this.f1737jtfZsNJMl;
                    if (callback != null) {
                        callback.mo355EcrQTnpuWeUzy(menuBuilder);
                    }
                }

                @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public boolean mo396zyhKqkFVOX(MenuBuilder menuBuilder, MenuItem menuItem) {
                    MenuBuilder.Callback callback = Toolbar.this.f1737jtfZsNJMl;
                    return callback != null && callback.mo396zyhKqkFVOX(menuBuilder, menuItem);
                }
            });
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f181zyhKqkFVOX = (this.f1716OXoBRSAa & 112) | 8388613;
            this.f1738hKqkFVOX.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            m1584oBRSAaY(this.f1738hKqkFVOX, false);
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m1569sNJMlCixm(Context context, int i) {
        this.f1709XoBRSAaYbLdHgw = i;
        TextView textView = this.f1722EcrQTnpuWeUz;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m1570Cixm(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m1571ixm(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.f1715x6428a58a & 112;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m1572ixm(List list, int i) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(i, getLayoutDirection());
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f1767EcrQTnpuWeUzy == 0 && m1566YbLdHgwGPDjtfZsN(childAt) && m1582OXoBRSAaYbL(layoutParams.f181zyhKqkFVOX) == iM4834EcrQTnpuWeUzy) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f1767EcrQTnpuWeUzy == 0 && m1566YbLdHgwGPDjtfZsN(childAt2) && m1582OXoBRSAaYbL(layoutParams2.f181zyhKqkFVOX) == iM4834EcrQTnpuWeUzy) {
                list.add(childAt2);
            }
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean m1573EcrQTnpuWeUz() {
        ActionMenuView actionMenuView = this.f1738hKqkFVOX;
        return actionMenuView != null && actionMenuView.m947EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m1574YbLdHgw(int i, int i2) {
        m1548fZsNJMl();
        this.f1704zyhKq.m1399qkFVOXoBRSAaY(i, i2);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m1575puWeUzyhK() {
        ActionMenuView actionMenuView = this.f1738hKqkFVOX;
        if (actionMenuView != null) {
            actionMenuView.m948RSAaY();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m1576YbLdHgwGPDjtfZsN() {
        if (this.f1727LdHgwGPDjtfZsNJM == null) {
            this.f1727LdHgwGPDjtfZsNJM = new AppCompatImageView(getContext());
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m1577LdHgwGPDjtfZsNJM(View view) {
        return view.getParent() == this || this.f1718Cixm.contains(view);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m1578zyhKq() {
        if (this.f1708RSAaY == null) {
            this.f1708RSAaY = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f181zyhKqkFVOX = (this.f1716OXoBRSAa & 112) | 8388611;
            this.f1708RSAaY.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int m1579AaYbLdHgwGPDjtfZ(List list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int measuredWidth = 0;
        while (i3 < size) {
            View view = (View) list.get(i3);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i;
            int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i2;
            int iMax = Math.max(0, i4);
            int iMax2 = Math.max(0, i5);
            int iMax3 = Math.max(0, -i4);
            int iMax4 = Math.max(0, -i5);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i3++;
            i2 = iMax4;
            i = iMax3;
        }
        return measuredWidth;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m1580jtfZsNJMlC() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1738hKqkFVOX) != null && actionMenuView.m951eUzyhK();
    }

    @Override // androidx.core.view.MenuHost
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo33xm(MenuProvider menuProvider) {
        this.f1713SAaYbLdH.m4847zyhKqkFVOX(menuProvider);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m1581qkFVOXoBRSAaY() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f1697EcrQTnpuW;
        MenuItemImpl menuItemImpl = expandedActionViewMenuPresenter == null ? null : expandedActionViewMenuPresenter.f1744EcrQTnpuWeUz;
        if (menuItemImpl != null) {
            menuItemImpl.collapseActionView();
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m1582OXoBRSAaYbL(int i) {
        int layoutDirection = getLayoutDirection();
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(i, layoutDirection) & 7;
        if (iM4834EcrQTnpuWeUzy == 1 || iM4834EcrQTnpuWeUzy == 3 || iM4834EcrQTnpuWeUzy == 5) {
            return iM4834EcrQTnpuWeUzy;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ActionBar.LayoutParams) {
            return new LayoutParams((ActionBar.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m1584oBRSAaY(View view, boolean z) {
        LayoutParams layoutParamsGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParamsGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            layoutParamsGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        }
        layoutParamsGenerateLayoutParams.f1767EcrQTnpuWeUzy = 1;
        if (!z || this.f1714ZsNJMlCixm == null) {
            addView(view, layoutParamsGenerateLayoutParams);
        } else {
            view.setLayoutParams(layoutParamsGenerateLayoutParams);
            this.f1718Cixm.add(view);
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void m1585VOXoBRSAaYb(Context context, int i) {
        this.f1712eUzyhK = i;
        TextView textView = this.f1706VOXoBRSAa;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean m1586Cixm() {
        ActionMenuView actionMenuView = this.f1738hKqkFVOX;
        return actionMenuView != null && actionMenuView.m958VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean m1587jtfZsNJMlC() {
        ActionMenuView actionMenuView = this.f1738hKqkFVOX;
        return actionMenuView != null && actionMenuView.m954Cixm();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean m1588hKqkFVOX() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f1697EcrQTnpuW;
        return (expandedActionViewMenuPresenter == null || expandedActionViewMenuPresenter.f1744EcrQTnpuWeUz == null) ? false : true;
    }

    public static class LayoutParams extends ActionBar.LayoutParams {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1767EcrQTnpuWeUzy;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1767EcrQTnpuWeUzy = 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m1594zyhKqkFVOX(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1767EcrQTnpuWeUzy = 0;
            this.f181zyhKqkFVOX = 8388627;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f1767EcrQTnpuWeUzy = 0;
            this.f1767EcrQTnpuWeUzy = layoutParams.f1767EcrQTnpuWeUzy;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1767EcrQTnpuWeUzy = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1767EcrQTnpuWeUzy = 0;
            m1594zyhKqkFVOX(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1767EcrQTnpuWeUzy = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1715x6428a58a = 8388627;
        this.f1698 = new ArrayList();
        this.f1718Cixm = new ArrayList();
        this.f1728MlCixm = new int[2];
        this.f1713SAaYbLdH = new MenuHostHelper(new Runnable() { // from class: com.dev47apps.obsdroidcam.Hm
            @Override // java.lang.Runnable
            public final void run() {
                this.f16993hKqkFVOX.m1556RSAaY();
            }
        });
        this.f1726zyhK = new ArrayList();
        this.f1694RSAaYbLdHg = new ActionMenuView.OnMenuItemClickListener() { // from class: androidx.appcompat.widget.Toolbar.1
            @Override // androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (Toolbar.this.f1713SAaYbLdH.m4845RSAaYb(menuItem)) {
                    return true;
                }
                OnMenuItemClickListener onMenuItemClickListener = Toolbar.this.f1701Cixm;
                if (onMenuItemClickListener != null) {
                    return onMenuItemClickListener.onMenuItemClick(menuItem);
                }
                return false;
            }
        };
        this.f1724qkFVOXoB = new Runnable() { // from class: androidx.appcompat.widget.Toolbar.2
            @Override // java.lang.Runnable
            public void run() {
                Toolbar.this.m1586Cixm();
            }
        };
        Context context2 = getContext();
        int[] iArr = R.styleable.Toolbar;
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context2, attributeSet, iArr, i, 0);
        ViewCompat.m4944Cixm(this, context, iArr, attributeSet, tintTypedArrayM1521xm.m1540OXoBRSAaYbL(), i, 0);
        this.f1709XoBRSAaYbLdHgw = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.Toolbar_titleTextAppearance, 0);
        this.f1712eUzyhK = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.f1715x6428a58a = tintTypedArrayM1521xm.m1523DjtfZs(R.styleable.Toolbar_android_gravity, this.f1715x6428a58a);
        this.f1716OXoBRSAa = tintTypedArrayM1521xm.m1523DjtfZs(R.styleable.Toolbar_buttonGravity, 48);
        int iM1542oBRSAaY = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_titleMargin, 0);
        int i2 = R.styleable.Toolbar_titleMargins;
        iM1542oBRSAaY = tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2) ? tintTypedArrayM1521xm.m1542oBRSAaY(i2, iM1542oBRSAaY) : iM1542oBRSAaY;
        this.f1719sNJMlCixm = iM1542oBRSAaY;
        this.f1731VOXoBRSAaYb = iM1542oBRSAaY;
        this.f1700xb13f1487 = iM1542oBRSAaY;
        this.f1702OXoBRS = iM1542oBRSAaY;
        int iM1542oBRSAaY2 = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_titleMarginStart, -1);
        if (iM1542oBRSAaY2 >= 0) {
            this.f1702OXoBRS = iM1542oBRSAaY2;
        }
        int iM1542oBRSAaY3 = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_titleMarginEnd, -1);
        if (iM1542oBRSAaY3 >= 0) {
            this.f1700xb13f1487 = iM1542oBRSAaY3;
        }
        int iM1542oBRSAaY4 = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_titleMarginTop, -1);
        if (iM1542oBRSAaY4 >= 0) {
            this.f1731VOXoBRSAaYb = iM1542oBRSAaY4;
        }
        int iM1542oBRSAaY5 = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_titleMarginBottom, -1);
        if (iM1542oBRSAaY5 >= 0) {
            this.f1719sNJMlCixm = iM1542oBRSAaY5;
        }
        this.f1725YbLdHgw = tintTypedArrayM1521xm.m1538jtfZsNJMlC(R.styleable.Toolbar_maxButtonHeight, -1);
        int iM1542oBRSAaY6 = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_contentInsetStart, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        int iM1542oBRSAaY7 = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_contentInsetEnd, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        int iM1538jtfZsNJMlC = tintTypedArrayM1521xm.m1538jtfZsNJMlC(R.styleable.Toolbar_contentInsetLeft, 0);
        int iM1538jtfZsNJMlC2 = tintTypedArrayM1521xm.m1538jtfZsNJMlC(R.styleable.Toolbar_contentInsetRight, 0);
        m1548fZsNJMl();
        this.f1704zyhKq.m1400oBRSAaY(iM1538jtfZsNJMlC, iM1538jtfZsNJMlC2);
        if (iM1542oBRSAaY6 != Integer.MIN_VALUE || iM1542oBRSAaY7 != Integer.MIN_VALUE) {
            this.f1704zyhKq.m1399qkFVOXoBRSAaY(iM1542oBRSAaY6, iM1542oBRSAaY7);
        }
        this.f1717YbLdHgwGPDjtfZsN = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_contentInsetStartWithNavigation, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        this.f1732Cixm = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.Toolbar_contentInsetEndWithActions, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        this.f1733jtfZsNJMlC = tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.Toolbar_collapseIcon);
        this.f1710zyhKqkFVO = tintTypedArrayM1521xm.m1526EcrQTnpuWeU(R.styleable.Toolbar_collapseContentDescription);
        CharSequence charSequenceM1526EcrQTnpuWeU = tintTypedArrayM1521xm.m1526EcrQTnpuWeU(R.styleable.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceM1526EcrQTnpuWeU)) {
            setTitle(charSequenceM1526EcrQTnpuWeU);
        }
        CharSequence charSequenceM1526EcrQTnpuWeU2 = tintTypedArrayM1521xm.m1526EcrQTnpuWeU(R.styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceM1526EcrQTnpuWeU2)) {
            setSubtitle(charSequenceM1526EcrQTnpuWeU2);
        }
        this.f1705EcrQTnpuWeU = getContext();
        setPopupTheme(tintTypedArrayM1521xm.m1536zyhKq(R.styleable.Toolbar_popupTheme, 0));
        Drawable drawableM1539qkFVOXoBRSAaY = tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.Toolbar_navigationIcon);
        if (drawableM1539qkFVOXoBRSAaY != null) {
            setNavigationIcon(drawableM1539qkFVOXoBRSAaY);
        }
        CharSequence charSequenceM1526EcrQTnpuWeU3 = tintTypedArrayM1521xm.m1526EcrQTnpuWeU(R.styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(charSequenceM1526EcrQTnpuWeU3)) {
            setNavigationContentDescription(charSequenceM1526EcrQTnpuWeU3);
        }
        Drawable drawableM1539qkFVOXoBRSAaY2 = tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.Toolbar_logo);
        if (drawableM1539qkFVOXoBRSAaY2 != null) {
            setLogo(drawableM1539qkFVOXoBRSAaY2);
        }
        CharSequence charSequenceM1526EcrQTnpuWeU4 = tintTypedArrayM1521xm.m1526EcrQTnpuWeU(R.styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(charSequenceM1526EcrQTnpuWeU4)) {
            setLogoDescription(charSequenceM1526EcrQTnpuWeU4);
        }
        int i3 = R.styleable.Toolbar_titleTextColor;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i3)) {
            setTitleTextColor(tintTypedArrayM1521xm.m1532ixm(i3));
        }
        int i4 = R.styleable.Toolbar_subtitleTextColor;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i4)) {
            setSubtitleTextColor(tintTypedArrayM1521xm.m1532ixm(i4));
        }
        int i5 = R.styleable.Toolbar_menu;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i5)) {
            m1555VOXoBRSAa(tintTypedArrayM1521xm.m1536zyhKq(i5, 0));
        }
        tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1552lCixm();
        }
        ImageButton imageButton = this.f1696lCixm;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m1552lCixm();
            this.f1696lCixm.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f1696lCixm;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f1733jtfZsNJMlC);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m1576YbLdHgwGPDjtfZsN();
            if (!m1577LdHgwGPDjtfZsNJM(this.f1727LdHgwGPDjtfZsNJM)) {
                m1584oBRSAaY(this.f1727LdHgwGPDjtfZsNJM, true);
            }
        } else {
            ImageView imageView = this.f1727LdHgwGPDjtfZsNJM;
            if (imageView != null && m1577LdHgwGPDjtfZsNJM(imageView)) {
                removeView(this.f1727LdHgwGPDjtfZsNJM);
                this.f1718Cixm.remove(this.f1727LdHgwGPDjtfZsNJM);
            }
        }
        ImageView imageView2 = this.f1727LdHgwGPDjtfZsNJM;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1576YbLdHgwGPDjtfZsN();
        }
        ImageView imageView = this.f1727LdHgwGPDjtfZsNJM;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1578zyhKq();
        }
        ImageButton imageButton = this.f1708RSAaY;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            TooltipCompat.m1610zyhKqkFVOX(this.f1708RSAaY, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m1578zyhKq();
            if (!m1577LdHgwGPDjtfZsNJM(this.f1708RSAaY)) {
                m1584oBRSAaY(this.f1708RSAaY, true);
            }
        } else {
            ImageButton imageButton = this.f1708RSAaY;
            if (imageButton != null && m1577LdHgwGPDjtfZsNJM(imageButton)) {
                removeView(this.f1708RSAaY);
                this.f1718Cixm.remove(this.f1708RSAaY);
            }
        }
        ImageButton imageButton2 = this.f1708RSAaY;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1706VOXoBRSAa;
            if (textView != null && m1577LdHgwGPDjtfZsNJM(textView)) {
                removeView(this.f1706VOXoBRSAa);
                this.f1718Cixm.remove(this.f1706VOXoBRSAa);
            }
        } else {
            if (this.f1706VOXoBRSAa == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1706VOXoBRSAa = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1706VOXoBRSAa.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1712eUzyhK;
                if (i != 0) {
                    this.f1706VOXoBRSAa.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1735tfZsNJMlCixm;
                if (colorStateList != null) {
                    this.f1706VOXoBRSAa.setTextColor(colorStateList);
                }
            }
            if (!m1577LdHgwGPDjtfZsNJM(this.f1706VOXoBRSAa)) {
                m1584oBRSAaY(this.f1706VOXoBRSAa, true);
            }
        }
        TextView textView2 = this.f1706VOXoBRSAa;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1734Cixm = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f1735tfZsNJMlCixm = colorStateList;
        TextView textView = this.f1706VOXoBRSAa;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1722EcrQTnpuWeUz;
            if (textView != null && m1577LdHgwGPDjtfZsNJM(textView)) {
                removeView(this.f1722EcrQTnpuWeUz);
                this.f1718Cixm.remove(this.f1722EcrQTnpuWeUz);
            }
        } else {
            if (this.f1722EcrQTnpuWeUz == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1722EcrQTnpuWeUz = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1722EcrQTnpuWeUz.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1709XoBRSAaYbLdHgw;
                if (i != 0) {
                    this.f1722EcrQTnpuWeUz.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1707LdHgwGPDjtfZ;
                if (colorStateList != null) {
                    this.f1722EcrQTnpuWeUz.setTextColor(colorStateList);
                }
            }
            if (!m1577LdHgwGPDjtfZsNJM(this.f1722EcrQTnpuWeUz)) {
                m1584oBRSAaY(this.f1722EcrQTnpuWeUz, true);
            }
        }
        TextView textView2 = this.f1722EcrQTnpuWeUz;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1729ixm = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1707LdHgwGPDjtfZ = colorStateList;
        TextView textView = this.f1722EcrQTnpuWeUz;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.widget.Toolbar.SavedState.1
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
        public int f1768VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public boolean f1769RSAaY;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1768VOXoBRSAa = parcel.readInt();
            this.f1769RSAaY = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f1768VOXoBRSAa);
            parcel.writeInt(this.f1769RSAaY ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
