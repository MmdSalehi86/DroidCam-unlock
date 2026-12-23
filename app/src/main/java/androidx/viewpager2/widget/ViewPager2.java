package androidx.viewpager2.widget;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.StatefulAdapter;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f15380lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f15381xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public RecyclerView.ItemAnimator f15382OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public AccessibilityProvider f15383zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public RecyclerView f15384EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public CompositeOnPageChangeCallback f15385VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f15386RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public ScrollEventAdapter f15387XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public LinearLayoutManager f15388zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public CompositeOnPageChangeCallback f15389eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Parcelable f15390ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public FakeDrag f15391OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f15392sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public PagerSnapHelper f15393Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Rect f15394EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public PageTransformerAdapter f15395YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f15396LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f15397VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public RecyclerView.AdapterDataObserver f15398jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Rect f15399hKqkFVOX;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$1, reason: invalid class name */
    public class AnonymousClass1 extends DataSetChangeObserver {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ViewPager2 f15400zyhKqkFVOX;

        @Override // androidx.viewpager2.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            ViewPager2 viewPager2 = this.f15400zyhKqkFVOX;
            viewPager2.f15396LdHgwGPDjtfZsNJM = true;
            viewPager2.f15387XoBRSAaYbLdHgw.m15458DjtfZs();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$2, reason: invalid class name */
    class AnonymousClass2 extends OnPageChangeCallback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ViewPager2 f15401zyhKqkFVOX;

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo15440ixm(int i) {
            ViewPager2 viewPager2 = this.f15401zyhKqkFVOX;
            if (viewPager2.f15386RSAaY != i) {
                viewPager2.f15386RSAaY = i;
                viewPager2.f15383zyhKq.mo15489EcrQTnpuWeU();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo15441zyhKqkFVOX(int i) {
            if (i == 0) {
                this.f15401zyhKqkFVOX.m15474DjtfZs();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$3, reason: invalid class name */
    class AnonymousClass3 extends OnPageChangeCallback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ViewPager2 f15402zyhKqkFVOX;

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo15440ixm(int i) {
            this.f15402zyhKqkFVOX.clearFocus();
            if (this.f15402zyhKqkFVOX.hasFocus()) {
                this.f15402zyhKqkFVOX.f15384EcrQTnpuWeU.requestFocus(2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$4, reason: invalid class name */
    class AnonymousClass4 implements RecyclerView.OnChildAttachStateChangeListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo14000EcrQTnpuWeUzy(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo14003RSAaYb(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    public abstract class AccessibilityProvider {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean mo15485EcrQTnpuWeUzy(int i) {
            return false;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void mo15486DjtfZs() {
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean mo15487RSAaYb() {
            return false;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean mo15488fZsNJMl(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void mo15489EcrQTnpuWeU() {
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void mo15490lCixm(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void mo15491RSAaYbLdHgwGP() {
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public CharSequence mo15492qkFVOXoB() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean mo15493ixm(int i, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void mo15494puWeUzyhK(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean mo15495zyhKqkFVOX() {
            return false;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean mo15496YbLdHgwGPDjtfZsN(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void mo15497zyhKq(AccessibilityEvent accessibilityEvent) {
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void mo15498jtfZsNJMlC(RecyclerView.Adapter adapter) {
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public String mo15499qkFVOXoBRSAaY() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void mo15500OXoBRSAaYbL() {
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void mo15501zyhKqkFVOX() {
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void mo15502oBRSAaY(RecyclerView.Adapter adapter) {
        }
    }

    public class BasicAccessibilityProvider extends AccessibilityProvider {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ ViewPager2 f15403zyhKqkFVOX;

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo15485EcrQTnpuWeUzy(int i) {
            return (i == 8192 || i == 4096) && !this.f15403zyhKqkFVOX.m15478ixm();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public boolean mo15487RSAaYb() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public boolean mo15488fZsNJMl(int i) {
            if (mo15485EcrQTnpuWeUzy(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo15490lCixm(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.f15403zyhKqkFVOX.m15478ixm()) {
                return;
            }
            accessibilityNodeInfoCompat.m5357SAaYbLdH(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5557OXoBRSAaYbL);
            accessibilityNodeInfoCompat.m5357SAaYbLdH(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5558zyhKqkFVOX);
            accessibilityNodeInfoCompat.m5378EcrQTnpuWeUzyhK(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public CharSequence mo15492qkFVOXoB() {
            if (mo15487RSAaYb()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    public static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        private DataSetChangeObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            onChanged();
        }
    }

    public class LinearLayoutManagerImpl extends LinearLayoutManager {

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final /* synthetic */ ViewPager2 f15404Cixm;

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g */
        public boolean mo14395RSAaYbLdHg(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
        public void mo14434XoBRSAaYbLdH(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo14434XoBRSAaYbLdH(recycler, state, accessibilityNodeInfoCompat);
            this.f15404Cixm.f15383zyhKq.mo15490lCixm(accessibilityNodeInfoCompat);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ */
        public void mo14122xm(RecyclerView.State state, int[] iArr) {
            int offscreenPageLimit = this.f15404Cixm.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.mo14122xm(state, iArr);
                return;
            }
            int pageSize = this.f15404Cixm.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ */
        public boolean mo14481VOXoBRSAa(RecyclerView.Recycler recycler, RecyclerView.State state, int i, Bundle bundle) {
            return this.f15404Cixm.f15383zyhKq.mo15485EcrQTnpuWeUzy(i) ? this.f15404Cixm.f15383zyhKq.mo15488fZsNJMl(i) : super.mo14481VOXoBRSAa(recycler, state, i, bundle);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OffscreenPageLimit {
    }

    public static abstract class OnPageChangeCallback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo15449EcrQTnpuWeUzy(int i, float f, int i2) {
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo15440ixm(int i) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo15441zyhKqkFVOX(int i) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Orientation {
    }

    public class PageAwareAccessibilityProvider extends AccessibilityProvider {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AccessibilityViewCommand f15405EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final /* synthetic */ ViewPager2 f15406RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public RecyclerView.AdapterDataObserver f15407ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AccessibilityViewCommand f15408zyhKqkFVOX;

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$1, reason: invalid class name */
        public class AnonymousClass1 implements AccessibilityViewCommand {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ PageAwareAccessibilityProvider f15409zyhKqkFVOX;

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public boolean mo5454zyhKqkFVOX(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                this.f15409zyhKqkFVOX.m15503lCixm(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$2, reason: invalid class name */
        public class AnonymousClass2 implements AccessibilityViewCommand {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ PageAwareAccessibilityProvider f15410zyhKqkFVOX;

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public boolean mo5454zyhKqkFVOX(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                this.f15410zyhKqkFVOX.m15503lCixm(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$3, reason: invalid class name */
        class AnonymousClass3 extends DataSetChangeObserver {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ PageAwareAccessibilityProvider f15411zyhKqkFVOX;

            @Override // androidx.viewpager2.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                this.f15411zyhKqkFVOX.m15506xm();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo15486DjtfZs() {
            m15506xm();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public void mo15489EcrQTnpuWeU() {
            m15506xm();
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public void m15503lCixm(int i) {
            if (this.f15406RSAaYb.m15478ixm()) {
                this.f15406RSAaYb.m15477lCixm(i, true);
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final void m15504DjtfZsNJMl(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            int itemCount2;
            if (this.f15406RSAaYb.getAdapter() == null) {
                itemCount = 0;
                itemCount2 = 0;
            } else if (this.f15406RSAaYb.getOrientation() == 1) {
                itemCount = this.f15406RSAaYb.getAdapter().getItemCount();
                itemCount2 = 0;
            } else {
                itemCount2 = this.f15406RSAaYb.getAdapter().getItemCount();
                itemCount = 0;
            }
            AccessibilityNodeInfoCompat.m5319TnpuWeUzyhK(accessibilityNodeInfo).m5408oBRSAaYb(AccessibilityNodeInfoCompat.CollectionInfoCompat.m5442zyhKqkFVOX(itemCount, itemCount2, false, 0));
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public void mo15491RSAaYbLdHgwGP() {
            m15506xm();
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final void m15505ixm(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.Adapter adapter = this.f15406RSAaYb.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !this.f15406RSAaYb.m15478ixm()) {
                return;
            }
            if (this.f15406RSAaYb.f15386RSAaY > 0) {
                accessibilityNodeInfo.addAction(Segment.SIZE);
            }
            if (this.f15406RSAaYb.f15386RSAaY < itemCount - 1) {
                accessibilityNodeInfo.addAction(Buffer.SEGMENTING_THRESHOLD);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo15493ixm(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo15494puWeUzyhK(AccessibilityNodeInfo accessibilityNodeInfo) {
            m15504DjtfZsNJMl(accessibilityNodeInfo);
            m15505ixm(accessibilityNodeInfo);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo15495zyhKqkFVOX() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public boolean mo15496YbLdHgwGPDjtfZsN(int i, Bundle bundle) {
            if (!mo15493ixm(i, bundle)) {
                throw new IllegalStateException();
            }
            m15503lCixm(i == 8192 ? this.f15406RSAaYb.getCurrentItem() - 1 : this.f15406RSAaYb.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public void mo15497zyhKq(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(this.f15406RSAaYb);
            accessibilityEvent.setClassName(mo15499qkFVOXoBRSAaY());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo15498jtfZsNJMlC(RecyclerView.Adapter adapter) {
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.f15407ixm);
            }
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public void m15506xm() {
            int itemCount;
            ViewPager2 viewPager2 = this.f15406RSAaYb;
            int i = R.id.accessibilityActionPageLeft;
            ViewCompat.m4966Cixm(viewPager2, R.id.accessibilityActionPageLeft);
            ViewCompat.m4966Cixm(viewPager2, R.id.accessibilityActionPageRight);
            ViewCompat.m4966Cixm(viewPager2, R.id.accessibilityActionPageUp);
            ViewCompat.m4966Cixm(viewPager2, R.id.accessibilityActionPageDown);
            if (this.f15406RSAaYb.getAdapter() == null || (itemCount = this.f15406RSAaYb.getAdapter().getItemCount()) == 0 || !this.f15406RSAaYb.m15478ixm()) {
                return;
            }
            if (this.f15406RSAaYb.getOrientation() != 0) {
                if (this.f15406RSAaYb.f15386RSAaY < itemCount - 1) {
                    ViewCompat.m4958SAaYbLdH(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageDown, null), null, this.f15408zyhKqkFVOX);
                }
                if (this.f15406RSAaYb.f15386RSAaY > 0) {
                    ViewCompat.m4958SAaYbLdH(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageUp, null), null, this.f15405EcrQTnpuWeUzy);
                    return;
                }
                return;
            }
            boolean zM15473EcrQTnpuWeUzy = this.f15406RSAaYb.m15473EcrQTnpuWeUzy();
            int i2 = zM15473EcrQTnpuWeUzy ? 16908360 : 16908361;
            if (zM15473EcrQTnpuWeUzy) {
                i = 16908361;
            }
            if (this.f15406RSAaYb.f15386RSAaY < itemCount - 1) {
                ViewCompat.m4958SAaYbLdH(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i2, null), null, this.f15408zyhKqkFVOX);
            }
            if (this.f15406RSAaYb.f15386RSAaY > 0) {
                ViewCompat.m4958SAaYbLdH(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i, null), null, this.f15405EcrQTnpuWeUzy);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public String mo15499qkFVOXoBRSAaY() {
            if (mo15495zyhKqkFVOX()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
        public void mo15500OXoBRSAaYbL() {
            m15506xm();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public void mo15501zyhKqkFVOX() {
            m15506xm();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo15502oBRSAaY(RecyclerView.Adapter adapter) {
            m15506xm();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(this.f15407ixm);
            }
        }
    }

    public interface PageTransformer {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo15453zyhKqkFVOX(View view, float f);
    }

    public class PagerSnapHelperImpl extends PagerSnapHelper {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ ViewPager2 f15412jtfZsNJMlC;

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public View mo14164puWeUzyhK(RecyclerView.LayoutManager layoutManager) {
            if (this.f15412jtfZsNJMlC.m15480zyhKqkFVOX()) {
                return null;
            }
            return super.mo14164puWeUzyhK(layoutManager);
        }
    }

    public class RecyclerViewImpl extends RecyclerView {

        /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
        public final /* synthetic */ ViewPager2 f15413vIEcrQTnpuWeUz;

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return this.f15413vIEcrQTnpuWeUz.f15383zyhKq.mo15487RSAaYb() ? this.f15413vIEcrQTnpuWeUz.f15383zyhKq.mo15492qkFVOXoB() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(this.f15413vIEcrQTnpuWeUz.f15386RSAaY);
            accessibilityEvent.setToIndex(this.f15413vIEcrQTnpuWeUz.f15386RSAaY);
            this.f15413vIEcrQTnpuWeUz.f15383zyhKq.mo15497zyhKq(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return this.f15413vIEcrQTnpuWeUz.m15478ixm() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return this.f15413vIEcrQTnpuWeUz.m15478ixm() && super.onTouchEvent(motionEvent);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScrollState {
    }

    public static class SmoothScrollToPosition implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final RecyclerView f15417EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f15418hKqkFVOX;

        public SmoothScrollToPosition(int i, RecyclerView recyclerView) {
            this.f15418hKqkFVOX = i;
            this.f15417EcrQTnpuWeUz = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15417EcrQTnpuWeUz.m14235GPDjtfZsNJ(this.f15418hKqkFVOX);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.f15384EcrQTnpuWeU.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.f15384EcrQTnpuWeU.canScrollVertically(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).f15416hKqkFVOX;
            sparseArray.put(this.f15384EcrQTnpuWeU.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m15483qkFVOXoBRSAaY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f15383zyhKq.mo15495zyhKqkFVOX() ? this.f15383zyhKq.mo15499qkFVOXoBRSAaY() : super.getAccessibilityClassName();
    }

    public RecyclerView.Adapter getAdapter() {
        return this.f15384EcrQTnpuWeU.getAdapter();
    }

    public int getCurrentItem() {
        return this.f15386RSAaY;
    }

    public int getItemDecorationCount() {
        return this.f15384EcrQTnpuWeU.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f15392sNJMlCixm;
    }

    public int getOrientation() {
        return this.f15388zyhKqkFVO.m14077ZsNJMl();
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f15384EcrQTnpuWeU;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f15387XoBRSAaYbLdHgw.m15466puWeUzyhK();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f15383zyhKq.mo15494puWeUzyhK(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.f15384EcrQTnpuWeU.getMeasuredWidth();
        int measuredHeight = this.f15384EcrQTnpuWeU.getMeasuredHeight();
        this.f15399hKqkFVOX.left = getPaddingLeft();
        this.f15399hKqkFVOX.right = (i3 - i) - getPaddingRight();
        this.f15399hKqkFVOX.top = getPaddingTop();
        this.f15399hKqkFVOX.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f15399hKqkFVOX, this.f15394EcrQTnpuWeUz);
        RecyclerView recyclerView = this.f15384EcrQTnpuWeU;
        Rect rect = this.f15394EcrQTnpuWeUz;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f15396LdHgwGPDjtfZsNJM) {
            m15474DjtfZs();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChild(this.f15384EcrQTnpuWeU, i, i2);
        int measuredWidth = this.f15384EcrQTnpuWeU.getMeasuredWidth();
        int measuredHeight = this.f15384EcrQTnpuWeU.getMeasuredHeight();
        int measuredState = this.f15384EcrQTnpuWeU.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f15380lCixm = savedState.f15415EcrQTnpuWeUz;
        this.f15390ZsNJMlCixm = savedState.f15414VOXoBRSAa;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15416hKqkFVOX = this.f15384EcrQTnpuWeU.getId();
        int i = this.f15380lCixm;
        if (i == -1) {
            i = this.f15386RSAaY;
        }
        savedState.f15415EcrQTnpuWeUz = i;
        Parcelable parcelable = this.f15390ZsNJMlCixm;
        if (parcelable != null) {
            savedState.f15414VOXoBRSAa = parcelable;
            return savedState;
        }
        Object adapter = this.f15384EcrQTnpuWeU.getAdapter();
        if (adapter instanceof StatefulAdapter) {
            savedState.f15414VOXoBRSAa = ((StatefulAdapter) adapter).mo15429zyhKqkFVOX();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.f15383zyhKq.mo15493ixm(i, bundle) ? this.f15383zyhKq.mo15496YbLdHgwGPDjtfZsN(i, bundle) : super.performAccessibilityAction(i, bundle);
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f15384EcrQTnpuWeU.getAdapter();
        this.f15383zyhKq.mo15498jtfZsNJMlC(adapter2);
        m15476fZsNJMl(adapter2);
        this.f15384EcrQTnpuWeU.setAdapter(adapter);
        this.f15386RSAaY = 0;
        m15483qkFVOXoBRSAaY();
        this.f15383zyhKq.mo15502oBRSAaY(adapter);
        m15475RSAaYb(adapter);
    }

    public void setCurrentItem(int i) {
        m15479puWeUzyhK(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.f15383zyhKq.mo15491RSAaYbLdHgwGP();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f15392sNJMlCixm = i;
        this.f15384EcrQTnpuWeU.requestLayout();
    }

    public void setOrientation(int i) {
        this.f15388zyhKqkFVO.m14120YbLdHgwGPDjtfZsN(i);
        this.f15383zyhKq.mo15501zyhKqkFVOX();
    }

    public void setPageTransformer(PageTransformer pageTransformer) {
        if (pageTransformer != null) {
            if (!this.f15381xb13f1487) {
                this.f15382OXoBRS = this.f15384EcrQTnpuWeU.getItemAnimator();
                this.f15381xb13f1487 = true;
            }
            this.f15384EcrQTnpuWeU.setItemAnimator(null);
        } else if (this.f15381xb13f1487) {
            this.f15384EcrQTnpuWeU.setItemAnimator(this.f15382OXoBRS);
            this.f15382OXoBRS = null;
            this.f15381xb13f1487 = false;
        }
        if (pageTransformer == this.f15395YbLdHgw.m15456RSAaYb()) {
            return;
        }
        this.f15395YbLdHgw.m15457oBRSAaY(pageTransformer);
        m15482jtfZsNJMlC();
    }

    public void setUserInputEnabled(boolean z) {
        this.f15397VOXoBRSAaYb = z;
        this.f15383zyhKq.mo15500OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m15473EcrQTnpuWeUzy() {
        return this.f15388zyhKqkFVO.m14427SAaYbLdH() == 1;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m15474DjtfZs() {
        PagerSnapHelper pagerSnapHelper = this.f15393Cixm;
        if (pagerSnapHelper == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewMo14164puWeUzyhK = pagerSnapHelper.mo14164puWeUzyhK(this.f15388zyhKqkFVO);
        if (viewMo14164puWeUzyhK == null) {
            return;
        }
        int iM14484jtfZsNJMl = this.f15388zyhKqkFVO.m14484jtfZsNJMl(viewMo14164puWeUzyhK);
        if (iM14484jtfZsNJMl != this.f15386RSAaY && getScrollState() == 0) {
            this.f15389eUzyhK.mo15440ixm(iM14484jtfZsNJMl);
        }
        this.f15396LdHgwGPDjtfZsNJM = false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m15475RSAaYb(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f15398jtfZsNJMlC);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m15476fZsNJMl(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.f15398jtfZsNJMlC);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m15477lCixm(int i, boolean z) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f15380lCixm != -1) {
                this.f15380lCixm = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        if (iMin == this.f15386RSAaY && this.f15387XoBRSAaYbLdHgw.m15460fZsNJMl()) {
            return;
        }
        int i2 = this.f15386RSAaY;
        if (iMin == i2 && z) {
            return;
        }
        double dM15470qkFVOXoBRSAaY = i2;
        this.f15386RSAaY = iMin;
        this.f15383zyhKq.mo15489EcrQTnpuWeU();
        if (!this.f15387XoBRSAaYbLdHgw.m15460fZsNJMl()) {
            dM15470qkFVOXoBRSAaY = this.f15387XoBRSAaYbLdHgw.m15470qkFVOXoBRSAaY();
        }
        this.f15387XoBRSAaYbLdHgw.m15464qkFVOXoB(iMin, z);
        if (!z) {
            this.f15384EcrQTnpuWeU.m14332bLdHgwGPDjt(iMin);
            return;
        }
        double d = iMin;
        if (Math.abs(d - dM15470qkFVOXoBRSAaY) <= 3.0d) {
            this.f15384EcrQTnpuWeU.m14235GPDjtfZsNJ(iMin);
            return;
        }
        this.f15384EcrQTnpuWeU.m14332bLdHgwGPDjt(d > dM15470qkFVOXoBRSAaY ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f15384EcrQTnpuWeU;
        recyclerView.post(new SmoothScrollToPosition(iMin, recyclerView));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m15478ixm() {
        return this.f15397VOXoBRSAaYb;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m15479puWeUzyhK(int i, boolean z) {
        if (m15480zyhKqkFVOX()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        m15477lCixm(i, z);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m15480zyhKqkFVOX() {
        return this.f15391OXoBRSAa.m15454zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m15481YbLdHgwGPDjtfZsN(OnPageChangeCallback onPageChangeCallback) {
        this.f15385VOXoBRSAa.m15452oBRSAaY(onPageChangeCallback);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m15482jtfZsNJMlC() {
        if (this.f15395YbLdHgw.m15456RSAaYb() == null) {
            return;
        }
        double dM15470qkFVOXoBRSAaY = this.f15387XoBRSAaYbLdHgw.m15470qkFVOXoBRSAaY();
        int i = (int) dM15470qkFVOXoBRSAaY;
        float f = (float) (dM15470qkFVOXoBRSAaY - ((double) i));
        this.f15395YbLdHgw.mo15449EcrQTnpuWeUzy(i, f, Math.round(getPageSize() * f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m15483qkFVOXoBRSAaY() {
        RecyclerView.Adapter adapter;
        if (this.f15380lCixm == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f15390ZsNJMlCixm;
        if (parcelable != null) {
            if (adapter instanceof StatefulAdapter) {
                ((StatefulAdapter) adapter).mo15417EcrQTnpuWeUzy(parcelable);
            }
            this.f15390ZsNJMlCixm = null;
        }
        int iMax = Math.max(0, Math.min(this.f15380lCixm, adapter.getItemCount() - 1));
        this.f15386RSAaY = iMax;
        this.f15380lCixm = -1;
        this.f15384EcrQTnpuWeU.m14332bLdHgwGPDjt(iMax);
        this.f15383zyhKq.mo15486DjtfZs();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m15484oBRSAaY(OnPageChangeCallback onPageChangeCallback) {
        this.f15385VOXoBRSAa.m15450RSAaYb(onPageChangeCallback);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager2.widget.ViewPager2.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, classLoader) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }
        };

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public Parcelable f15414VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f15415EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f15416hKqkFVOX;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m15507zyhKqkFVOX(parcel, classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f15416hKqkFVOX);
            parcel.writeInt(this.f15415EcrQTnpuWeUz);
            parcel.writeParcelable(this.f15414VOXoBRSAa, i);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m15507zyhKqkFVOX(Parcel parcel, ClassLoader classLoader) {
            this.f15416hKqkFVOX = parcel.readInt();
            this.f15415EcrQTnpuWeUz = parcel.readInt();
            this.f15414VOXoBRSAa = parcel.readParcelable(classLoader);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            m15507zyhKqkFVOX(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
