package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.R;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Pools;
import androidx.core.view.GravityCompat;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2, NestedScrollingParent3 {

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final ThreadLocal f4447x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static final String f4448YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static final Comparator f4449ixm;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static final Class[] f4450Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final Pools.Pool f4451Cixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f4452lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public Drawable f4453xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f4454OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final NestedScrollingParentHelper f4455zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int[] f4456EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final List f4457VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final List f4458RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public View f4459XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int[] f4460zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public OnPreDrawListener f4461eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f4462ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f4463OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public OnApplyWindowInsetsListener f4464sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public View f4465Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final DirectedAcyclicGraph f4466EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public WindowInsetsCompat f4467YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Paint f4468LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public ViewGroup.OnHierarchyChangeListener f4469VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int[] f4470jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f4471hKqkFVOX;

    public interface AttachedBehavior {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        Behavior m3447zyhKqkFVOX();
    }

    public static abstract class Behavior<V extends View> {
        public Behavior() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean mo3448EcrQTnpuWeUzy(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
            return false;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float m3450RSAaYb(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void mo3451fZsNJMl() {
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m3452EcrQTnpuWeU(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr) {
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void mo3453lCixm(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean mo3454VOXoBRSAa(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            if (i2 == 0) {
                return m3463EcrQTnpuWeUz(coordinatorLayout, view, view2, view3, i);
            }
            return false;
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public void m3455RSAaY(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public void m3456lCixm(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public boolean mo3457sNJMlCixm(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            return false;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void m3458DjtfZsNJMl(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                m3473OXoBRSAaYbL(coordinatorLayout, view, view2, i, i2, i3, i4);
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean mo3459RSAaYbLdHgwGP(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
            return false;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean mo3460qkFVOXoB(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return false;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public void mo3461ixm(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
            m3458DjtfZsNJMl(coordinatorLayout, view, view2, i, i2, i3, i4, i5);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m3462ixm(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public boolean m3463EcrQTnpuWeUz(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
            return false;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean mo3464puWeUzyhK(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m3465zyhKqkFVOX(CoordinatorLayout coordinatorLayout, View view) {
            return m3450RSAaYb(coordinatorLayout, view) > 0.0f;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean mo3466YbLdHgwGPDjtfZsN(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public void mo3467LdHgwGPDjtfZsNJM(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            if (i == 0) {
                m3455RSAaY(coordinatorLayout, view, view2);
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public boolean m3468zyhKq(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2, boolean z) {
            return false;
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public void mo3469AaYbLdHgwGPDjtfZ(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public WindowInsetsCompat m3470jtfZsNJMlC(CoordinatorLayout coordinatorLayout, View view, WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public void m3471xm(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            if (i2 == 0) {
                m3456lCixm(coordinatorLayout, view, view2, view3, i);
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void mo3472qkFVOXoBRSAaY(LayoutParams layoutParams) {
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void m3473OXoBRSAaYbL(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4) {
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void mo3474zyhKqkFVOX(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            if (i3 == 0) {
                m3452EcrQTnpuWeU(coordinatorLayout, view, view2, i, i2, iArr);
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean mo3475oBRSAaY(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public boolean mo3476jtfZsNJMlC(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Parcelable mo3477hKqkFVOX(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface DefaultBehavior {
        Class value();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DispatchChangeEvent {
    }

    public class HierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        public HierarchyChangeListener() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f4469VOXoBRSAaYb;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m3413lCixm(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f4469VOXoBRSAaYb;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public class OnPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        public OnPreDrawListener() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m3413lCixm(0);
            return true;
        }
    }

    public static class ViewElevationComparator implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM4957eUzyhK = ViewCompat.m4957eUzyhK(view);
            float fM4957eUzyhK2 = ViewCompat.m4957eUzyhK(view2);
            if (fM4957eUzyhK > fM4957eUzyhK2) {
                return -1;
            }
            return fM4957eUzyhK < fM4957eUzyhK2 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f4448YbLdHgwGPDjtfZsN = r0 != null ? r0.getName() : null;
        f4449ixm = new ViewElevationComparator();
        f4450Cixm = new Class[]{Context.class, AttributeSet.class};
        f4447x6428a58a = new ThreadLocal();
        f4451Cixm = new Pools.SynchronizedPool(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static int m3405zyhKq(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static int m3406sNJMlCixm(int i) {
        if ((i & 7) == 0) {
            i |= 8388611;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static Behavior m3407Cixm(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f4448YbLdHgwGPDjtfZsN;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal threadLocal = f4447x6428a58a;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f4450Cixm);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (Behavior) constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m3408ixm(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        return i > i3 ? i3 : i;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static void m3409YbLdHgw(Rect rect) {
        rect.setEmpty();
        f4451Cixm.mo4739EcrQTnpuWeUzy(rect);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Rect m3410zyhKqkFVOX() {
        Rect rect = (Rect) f4451Cixm.mo4740zyhKqkFVOX();
        return rect == null ? new Rect() : rect;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static int m3411VOXoBRSAaYb(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Behavior behavior = layoutParams.f4484zyhKqkFVOX;
        if (behavior != null) {
            float fM3450RSAaYb = behavior.m3450RSAaYb(this, view);
            if (fM3450RSAaYb > 0.0f) {
                if (this.f4468LdHgwGPDjtfZsNJM == null) {
                    this.f4468LdHgwGPDjtfZsNJM = new Paint();
                }
                this.f4468LdHgwGPDjtfZsNJM.setColor(layoutParams.f4484zyhKqkFVOX.m3462ixm(this, view));
                this.f4468LdHgwGPDjtfZsNJM.setAlpha(m3408ixm(Math.round(fM3450RSAaYb * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f4468LdHgwGPDjtfZsNJM);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f4453xb13f1487;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final List<View> getDependencySortedChildren() {
        m3425eUzyhK();
        return Collections.unmodifiableList(this.f4471hKqkFVOX);
    }

    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f4467YbLdHgw;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f4455zyhKq.m4899zyhKqkFVOX();
    }

    public Drawable getStatusBarBackground() {
        return this.f4453xb13f1487;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m3415xb13f1487(false);
        if (this.f4463OXoBRSAa) {
            if (this.f4461eUzyhK == null) {
                this.f4461eUzyhK = new OnPreDrawListener();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f4461eUzyhK);
        }
        if (this.f4467YbLdHgw == null && ViewCompat.m4960sNJMlCixm(this)) {
            ViewCompat.m4980zyhK(this);
        }
        this.f4462ZsNJMlCixm = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m3415xb13f1487(false);
        if (this.f4463OXoBRSAa && this.f4461eUzyhK != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f4461eUzyhK);
        }
        View view = this.f4459XoBRSAaYbLdHgw;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f4462ZsNJMlCixm = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f4454OXoBRS || this.f4453xb13f1487 == null) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f4467YbLdHgw;
        int iM5227DjtfZs = windowInsetsCompat != null ? windowInsetsCompat.m5227DjtfZs() : 0;
        if (iM5227DjtfZs > 0) {
            this.f4453xb13f1487.setBounds(0, 0, getWidth(), iM5227DjtfZs);
            this.f4453xb13f1487.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m3415xb13f1487(true);
        }
        boolean zM3422XoBRSAaYbLdHgw = m3422XoBRSAaYbLdHgw(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM3422XoBRSAaYbLdHgw;
        }
        m3415xb13f1487(true);
        return zM3422XoBRSAaYbLdHgw;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Behavior behaviorM3496oBRSAaY;
        int iM4974EcrQTnpuWeUz = ViewCompat.m4974EcrQTnpuWeUz(this);
        int size = this.f4471hKqkFVOX.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) this.f4471hKqkFVOX.get(i5);
            if (view.getVisibility() != 8 && ((behaviorM3496oBRSAaY = ((LayoutParams) view.getLayoutParams()).m3496oBRSAaY()) == null || !behaviorM3496oBRSAaY.mo3449DjtfZs(this, view, iM4974EcrQTnpuWeUz))) {
                m3426ZsNJMlCixm(view, iM4974EcrQTnpuWeUz);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Behavior behaviorM3496oBRSAaY;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        View view;
        int i13;
        int i14;
        boolean zMo3460qkFVOXoB;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.m3425eUzyhK();
        coordinatorLayout.m3438jtfZsNJMlC();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iM4974EcrQTnpuWeUz = ViewCompat.m4974EcrQTnpuWeUz(coordinatorLayout);
        boolean z = iM4974EcrQTnpuWeUz == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i15 = paddingLeft + paddingRight;
        int i16 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z2 = coordinatorLayout.f4467YbLdHgw != null && ViewCompat.m4960sNJMlCixm(coordinatorLayout);
        int size3 = coordinatorLayout.f4471hKqkFVOX.size();
        int i17 = 0;
        int iCombineMeasuredStates = 0;
        while (i17 < size3) {
            View view2 = (View) coordinatorLayout.f4471hKqkFVOX.get(i17);
            int i18 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i8 = size3;
                i4 = i17;
                i9 = paddingLeft;
                i6 = iM4974EcrQTnpuWeUz;
                suggestedMinimumWidth = i18;
                i13 = paddingRight;
            } else {
                LayoutParams layoutParams = (LayoutParams) view2.getLayoutParams();
                int i19 = layoutParams.f4491oBRSAaY;
                if (i19 < 0 || mode == 0) {
                    i3 = suggestedMinimumHeight;
                } else {
                    int iM3424lCixm = coordinatorLayout.m3424lCixm(i19);
                    int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(m3405zyhKq(layoutParams.f4482ixm), iM4974EcrQTnpuWeUz) & 7;
                    i3 = suggestedMinimumHeight;
                    if ((iM4834EcrQTnpuWeUzy != 3 || z) && !(iM4834EcrQTnpuWeUzy == 5 && z)) {
                        if ((iM4834EcrQTnpuWeUzy == 5 && !z) || (iM4834EcrQTnpuWeUzy == 3 && z)) {
                            iMax = Math.max(0, iM3424lCixm - paddingLeft);
                        }
                        if (z2 || ViewCompat.m4960sNJMlCixm(view2)) {
                            iMakeMeasureSpec = i;
                            iMakeMeasureSpec2 = i2;
                        } else {
                            int iM5229fZsNJMl = coordinatorLayout.f4467YbLdHgw.m5229fZsNJMl() + coordinatorLayout.f4467YbLdHgw.m5240YbLdHgwGPDjtfZsN();
                            int iM5227DjtfZs = coordinatorLayout.f4467YbLdHgw.m5227DjtfZs() + coordinatorLayout.f4467YbLdHgw.m5231lCixm();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM5229fZsNJMl, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM5227DjtfZs, mode2);
                        }
                        behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY();
                        if (behaviorM3496oBRSAaY != null) {
                            i8 = size3;
                            int i20 = iMakeMeasureSpec;
                            view = view2;
                            int i21 = i3;
                            i6 = iM4974EcrQTnpuWeUz;
                            i7 = i21;
                            i9 = paddingLeft;
                            i10 = i18;
                            i13 = paddingRight;
                            i14 = iCombineMeasuredStates;
                            int i22 = iMakeMeasureSpec2;
                            zMo3460qkFVOXoB = behaviorM3496oBRSAaY.mo3460qkFVOXoB(this, view, i20, i5, i22, 0);
                            i12 = i20;
                            i11 = i22;
                            if (zMo3460qkFVOXoB) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i10, i15 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                            int iMax2 = Math.max(i7, i16 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            int i23 = i3;
                            i6 = iM4974EcrQTnpuWeUz;
                            i7 = i23;
                            i8 = size3;
                            i9 = paddingLeft;
                            i10 = i18;
                            i11 = iMakeMeasureSpec2;
                            i12 = iMakeMeasureSpec;
                            view = view2;
                            i13 = paddingRight;
                            i14 = iCombineMeasuredStates;
                        }
                        View view3 = view;
                        coordinatorLayout = this;
                        coordinatorLayout.m3419EcrQTnpuWeU(view3, i12, i5, i11, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i10, i15 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                        int iMax3 = Math.max(i7, i16 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iM3424lCixm);
                    }
                    int i24 = i17;
                    i5 = iMax;
                    i4 = i24;
                    if (z2) {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    } else {
                        iMakeMeasureSpec = i;
                        iMakeMeasureSpec2 = i2;
                    }
                    behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY();
                    if (behaviorM3496oBRSAaY != null) {
                        i8 = size3;
                        int i25 = iMakeMeasureSpec;
                        view = view2;
                        int i26 = i3;
                        i6 = iM4974EcrQTnpuWeUz;
                        i7 = i26;
                        i9 = paddingLeft;
                        i10 = i18;
                        i13 = paddingRight;
                        i14 = iCombineMeasuredStates;
                        int i27 = iMakeMeasureSpec2;
                        zMo3460qkFVOXoB = behaviorM3496oBRSAaY.mo3460qkFVOXoB(this, view, i25, i5, i27, 0);
                        i12 = i25;
                        i11 = i27;
                        if (zMo3460qkFVOXoB) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i10, i15 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                        int iMax4 = Math.max(i7, i16 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        int i28 = i3;
                        i6 = iM4974EcrQTnpuWeUz;
                        i7 = i28;
                        i8 = size3;
                        i9 = paddingLeft;
                        i10 = i18;
                        i11 = iMakeMeasureSpec2;
                        i12 = iMakeMeasureSpec;
                        view = view2;
                        i13 = paddingRight;
                        i14 = iCombineMeasuredStates;
                    }
                    View view4 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.m3419EcrQTnpuWeU(view4, i12, i5, i11, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i10, i15 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    int iMax5 = Math.max(i7, i16 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i4 = i17;
                i5 = 0;
                if (z2) {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                } else {
                    iMakeMeasureSpec = i;
                    iMakeMeasureSpec2 = i2;
                }
                behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY();
                if (behaviorM3496oBRSAaY != null) {
                    i8 = size3;
                    int i29 = iMakeMeasureSpec;
                    view = view2;
                    int i210 = i3;
                    i6 = iM4974EcrQTnpuWeUz;
                    i7 = i210;
                    i9 = paddingLeft;
                    i10 = i18;
                    i13 = paddingRight;
                    i14 = iCombineMeasuredStates;
                    int i211 = iMakeMeasureSpec2;
                    zMo3460qkFVOXoB = behaviorM3496oBRSAaY.mo3460qkFVOXoB(this, view, i29, i5, i211, 0);
                    i12 = i29;
                    i11 = i211;
                    if (zMo3460qkFVOXoB) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i10, i15 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    int iMax6 = Math.max(i7, i16 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    int i212 = i3;
                    i6 = iM4974EcrQTnpuWeUz;
                    i7 = i212;
                    i8 = size3;
                    i9 = paddingLeft;
                    i10 = i18;
                    i11 = iMakeMeasureSpec2;
                    i12 = iMakeMeasureSpec;
                    view = view2;
                    i13 = paddingRight;
                    i14 = iCombineMeasuredStates;
                }
                View view5 = view;
                coordinatorLayout = this;
                coordinatorLayout.m3419EcrQTnpuWeU(view5, i12, i5, i11, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i10, i15 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                int iMax7 = Math.max(i7, i16 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i14, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i17 = i4 + 1;
            paddingLeft = i9;
            paddingRight = i13;
            iM4974EcrQTnpuWeUz = i6;
            size3 = i8;
        }
        int i30 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i, (-16777216) & i30), View.resolveSizeAndState(suggestedMinimumHeight, i2, i30 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        Behavior behaviorM3496oBRSAaY;
        View view2;
        float f3;
        float f4;
        boolean z2;
        int childCount = getChildCount();
        int i = 0;
        boolean zM3468zyhKq = false;
        while (i < childCount) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f3 = f;
                f4 = f2;
                z2 = z;
            } else {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m3483lCixm(0) && (behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY()) != null) {
                    view2 = view;
                    f3 = f;
                    f4 = f2;
                    z2 = z;
                    zM3468zyhKq |= behaviorM3496oBRSAaY.m3468zyhKq(this, childAt, view2, f3, f4, z2);
                } else {
                    view2 = view;
                    f3 = f;
                    f4 = f2;
                    z2 = z;
                }
            }
            i++;
            view = view2;
            f = f3;
            f2 = f4;
            z = z2;
        }
        if (zM3468zyhKq) {
            m3413lCixm(1);
        }
        return zM3468zyhKq;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        Behavior behaviorM3496oBRSAaY;
        View view2;
        float f3;
        float f4;
        int childCount = getChildCount();
        int i = 0;
        boolean zMo3459RSAaYbLdHgwGP = false;
        while (i < childCount) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f3 = f;
                f4 = f2;
            } else {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m3483lCixm(0) && (behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY()) != null) {
                    view2 = view;
                    f3 = f;
                    f4 = f2;
                    zMo3459RSAaYbLdHgwGP |= behaviorM3496oBRSAaY.mo3459RSAaYbLdHgwGP(this, childAt, view2, f3, f4);
                } else {
                    view2 = view;
                    f3 = f;
                    f4 = f2;
                }
            }
            i++;
            view = view2;
            f = f3;
            f2 = f4;
        }
        return zMo3459RSAaYbLdHgwGP;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo900RSAaYbLdHgwGP(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo907YbLdHgwGPDjtfZsN(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo901qkFVOXoB(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m5711zyhKqkFVOX());
        SparseArray sparseArray = savedState.f4493VOXoBRSAa;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior behaviorM3496oBRSAaY = m3427sNJMlCixm(childAt).m3496oBRSAaY();
            if (id != -1 && behaviorM3496oBRSAaY != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                behaviorM3496oBRSAaY.mo3469AaYbLdHgwGPDjtfZ(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableMo3477hKqkFVOX;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior behaviorM3496oBRSAaY = ((LayoutParams) childAt.getLayoutParams()).m3496oBRSAaY();
            if (id != -1 && behaviorM3496oBRSAaY != null && (parcelableMo3477hKqkFVOX = behaviorM3496oBRSAaY.mo3477hKqkFVOX(this, childAt)) != null) {
                sparseArray.append(id, parcelableMo3477hKqkFVOX);
            }
        }
        savedState.f4493VOXoBRSAa = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo890DjtfZs(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo909zyhKq(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM3422XoBRSAaYbLdHgw;
        boolean zMo3476jtfZsNJMlC;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4465Cixm == null) {
            zM3422XoBRSAaYbLdHgw = m3422XoBRSAaYbLdHgw(motionEvent, 1);
            if (!zM3422XoBRSAaYbLdHgw) {
                zMo3476jtfZsNJMlC = false;
            }
            motionEventObtain = null;
            if (this.f4465Cixm == null) {
                zMo3476jtfZsNJMlC |= super.onTouchEvent(motionEvent);
            } else if (zM3422XoBRSAaYbLdHgw) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zMo3476jtfZsNJMlC;
            }
            m3415xb13f1487(false);
            return zMo3476jtfZsNJMlC;
        }
        zM3422XoBRSAaYbLdHgw = false;
        Behavior behaviorM3496oBRSAaY = ((LayoutParams) this.f4465Cixm.getLayoutParams()).m3496oBRSAaY();
        if (behaviorM3496oBRSAaY != null) {
            zMo3476jtfZsNJMlC = behaviorM3496oBRSAaY.mo3476jtfZsNJMlC(this, this.f4465Cixm, motionEvent);
        } else {
            zMo3476jtfZsNJMlC = false;
        }
        motionEventObtain = null;
        if (this.f4465Cixm == null) {
            zMo3476jtfZsNJMlC |= super.onTouchEvent(motionEvent);
        } else if (zM3422XoBRSAaYbLdHgw) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        m3415xb13f1487(false);
        return zMo3476jtfZsNJMlC;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Behavior behaviorM3496oBRSAaY = ((LayoutParams) view.getLayoutParams()).m3496oBRSAaY();
        if (behaviorM3496oBRSAaY == null || !behaviorM3496oBRSAaY.mo3457sNJMlCixm(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.f4452lCixm) {
            return;
        }
        m3415xb13f1487(false);
        this.f4452lCixm = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m3436ixm();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f4469VOXoBRSAaYb = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f4453xb13f1487;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f4453xb13f1487 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f4453xb13f1487.setState(getDrawableState());
                }
                DrawableCompat.m4337qkFVOXoB(this.f4453xb13f1487, ViewCompat.m4974EcrQTnpuWeUz(this));
                this.f4453xb13f1487.setVisible(getVisibility() == 0, false);
                this.f4453xb13f1487.setCallback(this);
            }
            ViewCompat.m4975YbLdHgwG(this);
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? ContextCompat.m4036oBRSAaY(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f4453xb13f1487;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.f4453xb13f1487.setVisible(z, false);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f4453xb13f1487;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m3412EcrQTnpuWeUzy() {
        if (this.f4462ZsNJMlCixm) {
            if (this.f4461eUzyhK == null) {
                this.f4461eUzyhK = new OnPreDrawListener();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f4461eUzyhK);
        }
        this.f4463OXoBRSAa = true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo890DjtfZs(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Behavior behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY();
                if (behaviorM3496oBRSAaY != null) {
                    boolean zMo3454VOXoBRSAa = behaviorM3496oBRSAaY.mo3454VOXoBRSAa(this, childAt, view, view2, i, i2);
                    z |= zMo3454VOXoBRSAa;
                    layoutParams.m3495zyhKqkFVOX(i2, zMo3454VOXoBRSAa);
                } else {
                    layoutParams.m3495zyhKqkFVOX(i2, false);
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m3413lCixm(int i) {
        int i2;
        Behavior behaviorM3496oBRSAaY;
        boolean zMo3464puWeUzyhK;
        int iM4974EcrQTnpuWeUz = ViewCompat.m4974EcrQTnpuWeUz(this);
        int size = this.f4471hKqkFVOX.size();
        Rect rectM3410zyhKqkFVOX = m3410zyhKqkFVOX();
        Rect rectM3410zyhKqkFVOX2 = m3410zyhKqkFVOX();
        Rect rectM3410zyhKqkFVOX3 = m3410zyhKqkFVOX();
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) this.f4471hKqkFVOX.get(i3);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (layoutParams.f4475DjtfZs == ((View) this.f4471hKqkFVOX.get(i4))) {
                        m3423zyhKqkFVO(view, iM4974EcrQTnpuWeUz);
                    }
                }
                m3416EcrQTnpuWeU(view, true, rectM3410zyhKqkFVOX2);
                if (layoutParams.f4488qkFVOXoBRSAaY != 0 && !rectM3410zyhKqkFVOX2.isEmpty()) {
                    int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(layoutParams.f4488qkFVOXoBRSAaY, iM4974EcrQTnpuWeUz);
                    int i5 = iM4834EcrQTnpuWeUzy & 112;
                    if (i5 == 48) {
                        rectM3410zyhKqkFVOX.top = Math.max(rectM3410zyhKqkFVOX.top, rectM3410zyhKqkFVOX2.bottom);
                    } else if (i5 == 80) {
                        rectM3410zyhKqkFVOX.bottom = Math.max(rectM3410zyhKqkFVOX.bottom, getHeight() - rectM3410zyhKqkFVOX2.top);
                    }
                    int i6 = iM4834EcrQTnpuWeUzy & 7;
                    if (i6 == 3) {
                        rectM3410zyhKqkFVOX.left = Math.max(rectM3410zyhKqkFVOX.left, rectM3410zyhKqkFVOX2.right);
                    } else if (i6 == 5) {
                        rectM3410zyhKqkFVOX.right = Math.max(rectM3410zyhKqkFVOX.right, getWidth() - rectM3410zyhKqkFVOX2.left);
                    }
                }
                if (layoutParams.f4483puWeUzyhK != 0 && view.getVisibility() == 0) {
                    m3445jtfZsNJMlC(view, rectM3410zyhKqkFVOX, iM4974EcrQTnpuWeUz);
                }
                if (i != 2) {
                    m3439xm(view, rectM3410zyhKqkFVOX3);
                    if (!rectM3410zyhKqkFVOX3.equals(rectM3410zyhKqkFVOX2)) {
                        m3430OXoBRSAa(view, rectM3410zyhKqkFVOX2);
                        for (i2 = i3 + 1; i2 < size; i2++) {
                            View view2 = (View) this.f4471hKqkFVOX.get(i2);
                            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
                            behaviorM3496oBRSAaY = layoutParams2.m3496oBRSAaY();
                            if (behaviorM3496oBRSAaY == null && behaviorM3496oBRSAaY.mo3475oBRSAaY(this, view2, view)) {
                                if (i == 0 && layoutParams2.m3492jtfZsNJMlC()) {
                                    layoutParams2.m3481fZsNJMl();
                                } else {
                                    if (i != 2) {
                                        zMo3464puWeUzyhK = behaviorM3496oBRSAaY.mo3464puWeUzyhK(this, view2, view);
                                    } else {
                                        behaviorM3496oBRSAaY.mo3453lCixm(this, view2, view);
                                        zMo3464puWeUzyhK = true;
                                    }
                                    if (i == 1) {
                                        layoutParams2.m3485RSAaYbLdHgwGP(zMo3464puWeUzyhK);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i2 < size) {
                        View view3 = (View) this.f4471hKqkFVOX.get(i2);
                        LayoutParams layoutParams3 = (LayoutParams) view3.getLayoutParams();
                        behaviorM3496oBRSAaY = layoutParams3.m3496oBRSAaY();
                        if (behaviorM3496oBRSAaY == null) {
                        }
                    }
                }
            }
        }
        m3409YbLdHgw(rectM3410zyhKqkFVOX);
        m3409YbLdHgw(rectM3410zyhKqkFVOX2);
        m3409YbLdHgw(rectM3410zyhKqkFVOX3);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m3414RSAaYb(LayoutParams layoutParams, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
        rect.set(iMax, iMax2, i + iMax, i2 + iMax2);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo892fZsNJMl(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        Behavior behaviorM3496oBRSAaY;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m3483lCixm(i5) && (behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY()) != null) {
                    int[] iArr2 = this.f4470jtfZsNJMlC;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behaviorM3496oBRSAaY.mo3461ixm(this, childAt, view, i, i2, i3, i4, i5, iArr2);
                    int[] iArr3 = this.f4470jtfZsNJMlC;
                    iMax = i3 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f4470jtfZsNJMlC;
                    iMax2 = i4 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            m3413lCixm(1);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m3415xb13f1487(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Behavior behaviorM3496oBRSAaY = ((LayoutParams) childAt.getLayoutParams()).m3496oBRSAaY();
            if (behaviorM3496oBRSAaY != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    behaviorM3496oBRSAaY.mo3466YbLdHgwGPDjtfZsN(this, childAt, motionEventObtain);
                } else {
                    behaviorM3496oBRSAaY.mo3476jtfZsNJMlC(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((LayoutParams) getChildAt(i2).getLayoutParams()).m3479DjtfZs();
        }
        this.f4465Cixm = null;
        this.f4452lCixm = false;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m3416EcrQTnpuWeU(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m3441OXoBRSAaYbL(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m3417OXoBRS() {
        if (this.f4462ZsNJMlCixm && this.f4461eUzyhK != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f4461eUzyhK);
        }
        this.f4463OXoBRSAa = false;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m3419EcrQTnpuWeU(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m3420VOXoBRSAa(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rectM3410zyhKqkFVOX = m3410zyhKqkFVOX();
        rectM3410zyhKqkFVOX.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        if (this.f4467YbLdHgw != null && ViewCompat.m4960sNJMlCixm(this) && !ViewCompat.m4960sNJMlCixm(view)) {
            rectM3410zyhKqkFVOX.left += this.f4467YbLdHgw.m5229fZsNJMl();
            rectM3410zyhKqkFVOX.top += this.f4467YbLdHgw.m5227DjtfZs();
            rectM3410zyhKqkFVOX.right -= this.f4467YbLdHgw.m5240YbLdHgwGPDjtfZsN();
            rectM3410zyhKqkFVOX.bottom -= this.f4467YbLdHgw.m5231lCixm();
        }
        Rect rectM3410zyhKqkFVOX2 = m3410zyhKqkFVOX();
        GravityCompat.m4835zyhKqkFVOX(m3406sNJMlCixm(layoutParams.f4482ixm), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM3410zyhKqkFVOX, rectM3410zyhKqkFVOX2, i);
        view.layout(rectM3410zyhKqkFVOX2.left, rectM3410zyhKqkFVOX2.top, rectM3410zyhKqkFVOX2.right, rectM3410zyhKqkFVOX2.bottom);
        m3409YbLdHgw(rectM3410zyhKqkFVOX);
        m3409YbLdHgw(rectM3410zyhKqkFVOX2);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m3421RSAaY(View view, View view2, int i) {
        Rect rectM3410zyhKqkFVOX = m3410zyhKqkFVOX();
        Rect rectM3410zyhKqkFVOX2 = m3410zyhKqkFVOX();
        try {
            m3441OXoBRSAaYbL(view2, rectM3410zyhKqkFVOX);
            m3428DjtfZsNJMl(view, i, rectM3410zyhKqkFVOX, rectM3410zyhKqkFVOX2);
            view.layout(rectM3410zyhKqkFVOX2.left, rectM3410zyhKqkFVOX2.top, rectM3410zyhKqkFVOX2.right, rectM3410zyhKqkFVOX2.bottom);
        } finally {
            m3409YbLdHgw(rectM3410zyhKqkFVOX);
            m3409YbLdHgw(rectM3410zyhKqkFVOX2);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean m3422XoBRSAaYbLdHgw(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f4457VOXoBRSAa;
        m3437AaYbLdHgwGPDjtfZ(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zMo3466YbLdHgwGPDjtfZsN = false;
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = (View) list.get(i2);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Behavior behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY();
            if (!(zMo3466YbLdHgwGPDjtfZsN || z) || actionMasked == 0) {
                if (!zMo3466YbLdHgwGPDjtfZsN && behaviorM3496oBRSAaY != null) {
                    if (i == 0) {
                        zMo3466YbLdHgwGPDjtfZsN = behaviorM3496oBRSAaY.mo3466YbLdHgwGPDjtfZsN(this, view, motionEvent);
                    } else if (i == 1) {
                        zMo3466YbLdHgwGPDjtfZsN = behaviorM3496oBRSAaY.mo3476jtfZsNJMlC(this, view, motionEvent);
                    }
                    if (zMo3466YbLdHgwGPDjtfZsN) {
                        this.f4465Cixm = view;
                    }
                }
                boolean zM3487ixm = layoutParams.m3487ixm();
                boolean zM3488puWeUzyhK = layoutParams.m3488puWeUzyhK(this, view);
                z = zM3488puWeUzyhK && !zM3487ixm;
                if (zM3488puWeUzyhK && !z) {
                    break;
                }
            } else if (behaviorM3496oBRSAaY != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    behaviorM3496oBRSAaY.mo3466YbLdHgwGPDjtfZsN(this, view, motionEventObtain);
                } else if (i == 1) {
                    behaviorM3496oBRSAaY.mo3476jtfZsNJMlC(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zMo3466YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m3423zyhKqkFVO(View view, int i) {
        Behavior behaviorM3496oBRSAaY;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.f4485YbLdHgwGPDjtfZsN != null) {
            Rect rectM3410zyhKqkFVOX = m3410zyhKqkFVOX();
            Rect rectM3410zyhKqkFVOX2 = m3410zyhKqkFVOX();
            Rect rectM3410zyhKqkFVOX3 = m3410zyhKqkFVOX();
            m3441OXoBRSAaYbL(layoutParams.f4485YbLdHgwGPDjtfZsN, rectM3410zyhKqkFVOX);
            m3416EcrQTnpuWeU(view, false, rectM3410zyhKqkFVOX2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m3432ixm(view, i, rectM3410zyhKqkFVOX, rectM3410zyhKqkFVOX3, layoutParams, measuredWidth, measuredHeight);
            boolean z = (rectM3410zyhKqkFVOX3.left == rectM3410zyhKqkFVOX2.left && rectM3410zyhKqkFVOX3.top == rectM3410zyhKqkFVOX2.top) ? false : true;
            m3414RSAaYb(layoutParams, rectM3410zyhKqkFVOX3, measuredWidth, measuredHeight);
            int i2 = rectM3410zyhKqkFVOX3.left - rectM3410zyhKqkFVOX2.left;
            int i3 = rectM3410zyhKqkFVOX3.top - rectM3410zyhKqkFVOX2.top;
            if (i2 != 0) {
                ViewCompat.m4964YbLdHgwGPDjtfZsN(view, i2);
            }
            if (i3 != 0) {
                ViewCompat.m4998Cixm(view, i3);
            }
            if (z && (behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY()) != null) {
                behaviorM3496oBRSAaY.mo3464puWeUzyhK(this, view, layoutParams.f4485YbLdHgwGPDjtfZsN);
            }
            m3409YbLdHgw(rectM3410zyhKqkFVOX);
            m3409YbLdHgw(rectM3410zyhKqkFVOX2);
            m3409YbLdHgw(rectM3410zyhKqkFVOX3);
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int m3424lCixm(int i) {
        int[] iArr = this.f4456EcrQTnpuWeU;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m3425eUzyhK() {
        this.f4471hKqkFVOX.clear();
        this.f4466EcrQTnpuWeUz.m3505ixm();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParamsM3427sNJMlCixm = m3427sNJMlCixm(childAt);
            layoutParamsM3427sNJMlCixm.m3480RSAaYb(this, childAt);
            this.f4466EcrQTnpuWeUz.m3501EcrQTnpuWeUzy(childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (layoutParamsM3427sNJMlCixm.m3478EcrQTnpuWeUzy(this, childAt, childAt2)) {
                        if (!this.f4466EcrQTnpuWeUz.m3502RSAaYb(childAt2)) {
                            this.f4466EcrQTnpuWeUz.m3501EcrQTnpuWeUzy(childAt2);
                        }
                        this.f4466EcrQTnpuWeUz.m3507zyhKqkFVOX(childAt2, childAt);
                    }
                }
            }
        }
        this.f4471hKqkFVOX.addAll(this.f4466EcrQTnpuWeUz.m3506puWeUzyhK());
        Collections.reverse(this.f4471hKqkFVOX);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m3426ZsNJMlCixm(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.m3489zyhKqkFVOX()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = layoutParams.f4485YbLdHgwGPDjtfZsN;
        if (view2 != null) {
            m3421RSAaY(view, view2, i);
            return;
        }
        int i2 = layoutParams.f4491oBRSAaY;
        if (i2 >= 0) {
            m3435LdHgwGPDjtfZsNJM(view, i2, i);
        } else {
            m3420VOXoBRSAa(view, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public LayoutParams m3427sNJMlCixm(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f4474EcrQTnpuWeUzy) {
            if (view instanceof AttachedBehavior) {
                Behavior behaviorM3447zyhKqkFVOX = ((AttachedBehavior) view).m3447zyhKqkFVOX();
                if (behaviorM3447zyhKqkFVOX == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                layoutParams.m3491zyhKq(behaviorM3447zyhKqkFVOX);
                layoutParams.f4474EcrQTnpuWeUzy = true;
                return layoutParams;
            }
            DefaultBehavior defaultBehavior = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                defaultBehavior = (DefaultBehavior) superclass.getAnnotation(DefaultBehavior.class);
                if (defaultBehavior != null) {
                    break;
                }
            }
            if (defaultBehavior != null) {
                try {
                    layoutParams.m3491zyhKq((Behavior) defaultBehavior.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e) {
                    Log.e("CoordinatorLayout", "Default behavior class " + defaultBehavior.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                }
            }
            layoutParams.f4474EcrQTnpuWeUzy = true;
        }
        return layoutParams;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m3428DjtfZsNJMl(View view, int i, Rect rect, Rect rect2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m3432ixm(view, i, rect, rect2, layoutParams, measuredWidth, measuredHeight);
        m3414RSAaYb(layoutParams, rect2, measuredWidth, measuredHeight);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final WindowInsetsCompat m3429x6428a58a(WindowInsetsCompat windowInsetsCompat) {
        if (ObjectsCompat.m4736zyhKqkFVOX(this.f4467YbLdHgw, windowInsetsCompat)) {
            return windowInsetsCompat;
        }
        this.f4467YbLdHgw = windowInsetsCompat;
        boolean z = false;
        boolean z2 = windowInsetsCompat != null && windowInsetsCompat.m5227DjtfZs() > 0;
        this.f4454OXoBRS = z2;
        if (!z2 && getBackground() == null) {
            z = true;
        }
        setWillNotDraw(z);
        WindowInsetsCompat windowInsetsCompatM3443oBRSAaY = m3443oBRSAaY(windowInsetsCompat);
        requestLayout();
        return windowInsetsCompatM3443oBRSAaY;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m3430OXoBRSAa(View view, Rect rect) {
        ((LayoutParams) view.getLayoutParams()).m3482EcrQTnpuWeU(rect);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m3431YbLdHgwGPDjtfZsN(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i2 = layoutParams.f4479lCixm;
        if (i2 != i) {
            ViewCompat.m4964YbLdHgwGPDjtfZsN(view, i - i2);
            layoutParams.f4479lCixm = i;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo900RSAaYbLdHgwGP(View view, int i, int i2, int[] iArr, int i3) {
        Behavior behaviorM3496oBRSAaY;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m3483lCixm(i3) && (behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY()) != null) {
                    int[] iArr2 = this.f4470jtfZsNJMlC;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behaviorM3496oBRSAaY.mo3474zyhKqkFVOX(this, childAt, view, i, i2, iArr2, i3);
                    int[] iArr3 = this.f4470jtfZsNJMlC;
                    iMax = i > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f4470jtfZsNJMlC;
                    iMax2 = i2 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            m3413lCixm(1);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo901qkFVOXoB(View view, View view2, int i, int i2) {
        Behavior behaviorM3496oBRSAaY;
        View view3;
        View view4;
        int i3;
        int i4;
        this.f4455zyhKq.m4898ixm(view, view2, i, i2);
        this.f4459XoBRSAaYbLdHgw = view2;
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.m3483lCixm(i2) && (behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY()) != null) {
                view3 = view;
                view4 = view2;
                i3 = i;
                i4 = i2;
                behaviorM3496oBRSAaY.m3471xm(this, childAt, view3, view4, i3, i4);
            } else {
                view3 = view;
                view4 = view2;
                i3 = i;
                i4 = i2;
            }
            i5++;
            view = view3;
            view2 = view4;
            i = i3;
            i2 = i4;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m3432ixm(View view, int i, Rect rect, Rect rect2, LayoutParams layoutParams, int i2, int i3) {
        int iWidth;
        int iHeight;
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(m3411VOXoBRSAaYb(layoutParams.f4482ixm), i);
        int iM4834EcrQTnpuWeUzy2 = GravityCompat.m4834EcrQTnpuWeUzy(m3406sNJMlCixm(layoutParams.f4476RSAaYb), i);
        int i4 = iM4834EcrQTnpuWeUzy & 7;
        int i5 = iM4834EcrQTnpuWeUzy & 112;
        int i6 = iM4834EcrQTnpuWeUzy2 & 7;
        int i7 = iM4834EcrQTnpuWeUzy2 & 112;
        if (i6 != 1) {
            iWidth = i6 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i7 != 16) {
            iHeight = i7 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i4 == 1) {
            iWidth -= i2 / 2;
        } else if (i4 != 5) {
            iWidth -= i2;
        }
        if (i5 == 16) {
            iHeight -= i3 / 2;
        } else if (i5 != 80) {
            iHeight -= i3;
        }
        rect2.set(iWidth, iHeight, i2 + iWidth, i3 + iHeight);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean m3433EcrQTnpuWeUz(View view, int i, int i2) {
        Rect rectM3410zyhKqkFVOX = m3410zyhKqkFVOX();
        m3441OXoBRSAaYbL(view, rectM3410zyhKqkFVOX);
        try {
            return rectM3410zyhKqkFVOX.contains(i, i2);
        } finally {
            m3409YbLdHgw(rectM3410zyhKqkFVOX);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo907YbLdHgwGPDjtfZsN(View view, int i, int i2, int i3, int i4, int i5) {
        mo892fZsNJMl(view, i, i2, i3, i4, 0, this.f4460zyhKqkFVO);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m3435LdHgwGPDjtfZsNJM(View view, int i, int i2) {
        int i3;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(m3405zyhKq(layoutParams.f4482ixm), i2);
        int i4 = iM4834EcrQTnpuWeUzy & 7;
        int i5 = iM4834EcrQTnpuWeUzy & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int iM3424lCixm = m3424lCixm(i) - measuredWidth;
        if (i4 == 1) {
            iM3424lCixm += measuredWidth / 2;
        } else if (i4 == 5) {
            iM3424lCixm += measuredWidth;
        }
        if (i5 != 16) {
            i3 = i5 != 80 ? 0 : measuredHeight;
        } else {
            i3 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, Math.min(iM3424lCixm, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, Math.min(i3, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m3436ixm() {
        if (!ViewCompat.m4960sNJMlCixm(this)) {
            ViewCompat.m4976qkFVOXoB(this, null);
            return;
        }
        if (this.f4464sNJMlCixm == null) {
            this.f4464sNJMlCixm = new OnApplyWindowInsetsListener() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.1
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public WindowInsetsCompat mo424zyhKqkFVOX(View view, WindowInsetsCompat windowInsetsCompat) {
                    return CoordinatorLayout.this.m3429x6428a58a(windowInsetsCompat);
                }
            };
        }
        ViewCompat.m4976qkFVOXoB(this, this.f4464sNJMlCixm);
        setSystemUiVisibility(1280);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo909zyhKq(View view, int i) {
        this.f4455zyhKq.m4897RSAaYb(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.m3483lCixm(i)) {
                Behavior behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY();
                if (behaviorM3496oBRSAaY != null) {
                    behaviorM3496oBRSAaY.mo3467LdHgwGPDjtfZsNJM(this, childAt, view, i);
                }
                layoutParams.m3490YbLdHgwGPDjtfZsN(i);
                layoutParams.m3481fZsNJMl();
            }
        }
        this.f4459XoBRSAaYbLdHgw = null;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m3437AaYbLdHgwGPDjtfZ(List list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator comparator = f4449ixm;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m3438jtfZsNJMlC() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (m3446hKqkFVOX(getChildAt(i))) {
                z = true;
                break;
            }
        }
        if (z != this.f4463OXoBRSAa) {
            if (z) {
                m3412EcrQTnpuWeUzy();
            } else {
                m3417OXoBRS();
            }
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m3439xm(View view, Rect rect) {
        rect.set(((LayoutParams) view.getLayoutParams()).m3493qkFVOXoBRSAaY());
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m3441OXoBRSAaYbL(View view, Rect rect) {
        ViewGroupUtils.m3513zyhKqkFVOX(this, view, rect);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public List m3442zyhKqkFVOX(View view) {
        List listM3509qkFVOXoBRSAaY = this.f4466EcrQTnpuWeUz.m3509qkFVOXoBRSAaY(view);
        this.f4458RSAaY.clear();
        if (listM3509qkFVOXoBRSAaY != null) {
            this.f4458RSAaY.addAll(listM3509qkFVOXoBRSAaY);
        }
        return this.f4458RSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final WindowInsetsCompat m3443oBRSAaY(WindowInsetsCompat windowInsetsCompat) {
        Behavior behaviorM3496oBRSAaY;
        if (windowInsetsCompat.m5234RSAaYbLdHgwGP()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (ViewCompat.m4960sNJMlCixm(childAt) && (behaviorM3496oBRSAaY = ((LayoutParams) childAt.getLayoutParams()).m3496oBRSAaY()) != null) {
                windowInsetsCompat = behaviorM3496oBRSAaY.m3470jtfZsNJMlC(this, childAt, windowInsetsCompat);
                if (windowInsetsCompat.m5234RSAaYbLdHgwGP()) {
                    return windowInsetsCompat;
                }
            }
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m3444Cixm(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i2 = layoutParams.f4477fZsNJMl;
        if (i2 != i) {
            ViewCompat.m4998Cixm(view, i - i2);
            layoutParams.f4477fZsNJMl = i;
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m3445jtfZsNJMlC(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int i3;
        int i4;
        int height;
        int i5;
        int i6;
        int i7;
        if (ViewCompat.m4997VOXoBRSAaYb(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Behavior behaviorM3496oBRSAaY = layoutParams.m3496oBRSAaY();
            Rect rectM3410zyhKqkFVOX = m3410zyhKqkFVOX();
            Rect rectM3410zyhKqkFVOX2 = m3410zyhKqkFVOX();
            rectM3410zyhKqkFVOX2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (behaviorM3496oBRSAaY == null || !behaviorM3496oBRSAaY.mo3448EcrQTnpuWeUzy(this, view, rectM3410zyhKqkFVOX)) {
                rectM3410zyhKqkFVOX.set(rectM3410zyhKqkFVOX2);
            } else if (!rectM3410zyhKqkFVOX2.contains(rectM3410zyhKqkFVOX)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM3410zyhKqkFVOX.toShortString() + " | Bounds:" + rectM3410zyhKqkFVOX2.toShortString());
            }
            m3409YbLdHgw(rectM3410zyhKqkFVOX2);
            if (rectM3410zyhKqkFVOX.isEmpty()) {
                m3409YbLdHgw(rectM3410zyhKqkFVOX);
                return;
            }
            int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(layoutParams.f4483puWeUzyhK, i);
            boolean z3 = true;
            if ((iM4834EcrQTnpuWeUzy & 48) != 48 || (i6 = (rectM3410zyhKqkFVOX.top - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - layoutParams.f4477fZsNJMl) >= (i7 = rect.top)) {
                z = false;
            } else {
                m3444Cixm(view, i7 - i6);
                z = true;
            }
            if ((iM4834EcrQTnpuWeUzy & 80) == 80 && (height = ((getHeight() - rectM3410zyhKqkFVOX.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + layoutParams.f4477fZsNJMl) < (i5 = rect.bottom)) {
                m3444Cixm(view, height - i5);
                z = true;
            }
            if (!z) {
                m3444Cixm(view, 0);
            }
            if ((iM4834EcrQTnpuWeUzy & 3) != 3 || (i3 = (rectM3410zyhKqkFVOX.left - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - layoutParams.f4479lCixm) >= (i4 = rect.left)) {
                z2 = false;
            } else {
                m3431YbLdHgwGPDjtfZsN(view, i4 - i3);
                z2 = true;
            }
            if ((iM4834EcrQTnpuWeUzy & 5) != 5 || (width = ((getWidth() - rectM3410zyhKqkFVOX.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + layoutParams.f4479lCixm) >= (i2 = rect.right)) {
                z3 = z2;
            } else {
                m3431YbLdHgwGPDjtfZsN(view, width - i2);
            }
            if (!z3) {
                m3431YbLdHgwGPDjtfZsN(view, 0);
            }
            m3409YbLdHgw(rectM3410zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m3446hKqkFVOX(View view) {
        return this.f4466EcrQTnpuWeUz.m3504lCixm(view);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i);
        this.f4471hKqkFVOX = new ArrayList();
        this.f4466EcrQTnpuWeUz = new DirectedAcyclicGraph();
        this.f4457VOXoBRSAa = new ArrayList();
        this.f4458RSAaY = new ArrayList();
        this.f4470jtfZsNJMlC = new int[2];
        this.f4460zyhKqkFVO = new int[2];
        this.f4455zyhKq = new NestedScrollingParentHelper(this);
        TypedArray typedArrayObtainStyledAttributes = i == 0 ? context.obtainStyledAttributes(attributeSet, R.styleable.CoordinatorLayout, 0, R.style.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, R.styleable.CoordinatorLayout, i, 0);
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, R.styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, R.styleable.CoordinatorLayout, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f4456EcrQTnpuWeU = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f4456EcrQTnpuWeU.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = coordinatorLayout.f4456EcrQTnpuWeU;
                iArr[i2] = (int) (iArr[i2] * f);
            }
        }
        coordinatorLayout.f4453xb13f1487 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.CoordinatorLayout_statusBarBackground);
        typedArrayObtainStyledAttributes.recycle();
        m3436ixm();
        super.setOnHierarchyChangeListener(new HierarchyChangeListener());
        if (ViewCompat.m4987AaYbLdHgwGPDjtfZ(this) == 0) {
            ViewCompat.m4947AaYbLdH(this, 1);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState.1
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
        public SparseArray f4493VOXoBRSAa;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i = parcel.readInt();
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f4493VOXoBRSAa = new SparseArray(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.f4493VOXoBRSAa.append(iArr[i2], parcelableArray[i2]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray sparseArray = this.f4493VOXoBRSAa;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f4493VOXoBRSAa.keyAt(i2);
                parcelableArr[i2] = (Parcelable) this.f4493VOXoBRSAa.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f4474EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public View f4475DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f4476RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f4477fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public boolean f4478EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f4479lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean f4480RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f4481qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f4482ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f4483puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Behavior f4484zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public View f4485YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public boolean f4486zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f4487jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f4488qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public Object f4489OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final Rect f4490zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4491oBRSAaY;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4474EcrQTnpuWeUzy = false;
            this.f4482ixm = 0;
            this.f4476RSAaYb = 0;
            this.f4491oBRSAaY = -1;
            this.f4487jtfZsNJMlC = -1;
            this.f4488qkFVOXoBRSAaY = 0;
            this.f4483puWeUzyhK = 0;
            this.f4490zyhKqkFVOX = new Rect();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m3478EcrQTnpuWeUzy(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f4475DjtfZs || m3494OXoBRSAaYbL(view2, ViewCompat.m4974EcrQTnpuWeUz(coordinatorLayout))) {
                return true;
            }
            Behavior behavior = this.f4484zyhKqkFVOX;
            return behavior != null && behavior.mo3475oBRSAaY(coordinatorLayout, view, view2);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m3479DjtfZs() {
            this.f4481qkFVOXoB = false;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public View m3480RSAaYb(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f4487jtfZsNJMlC == -1) {
                this.f4475DjtfZs = null;
                this.f4485YbLdHgwGPDjtfZsN = null;
                return null;
            }
            if (this.f4485YbLdHgwGPDjtfZsN == null || !m3484DjtfZsNJMl(view, coordinatorLayout)) {
                m3486qkFVOXoB(view, coordinatorLayout);
            }
            return this.f4485YbLdHgwGPDjtfZsN;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m3481fZsNJMl() {
            this.f4478EcrQTnpuWeU = false;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m3482EcrQTnpuWeU(Rect rect) {
            this.f4490zyhKqkFVOX.set(rect);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean m3483lCixm(int i) {
            if (i == 0) {
                return this.f4486zyhKq;
            }
            if (i != 1) {
                return false;
            }
            return this.f4480RSAaYbLdHgwGP;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final boolean m3484DjtfZsNJMl(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f4485YbLdHgwGPDjtfZsN.getId() != this.f4487jtfZsNJMlC) {
                return false;
            }
            View view2 = this.f4485YbLdHgwGPDjtfZsN;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f4475DjtfZs = null;
                    this.f4485YbLdHgwGPDjtfZsN = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f4475DjtfZs = view2;
            return true;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m3485RSAaYbLdHgwGP(boolean z) {
            this.f4478EcrQTnpuWeU = z;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final void m3486qkFVOXoB(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f4487jtfZsNJMlC);
            this.f4485YbLdHgwGPDjtfZsN = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f4475DjtfZs = null;
                    this.f4485YbLdHgwGPDjtfZsN = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f4487jtfZsNJMlC) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f4475DjtfZs = null;
                this.f4485YbLdHgwGPDjtfZsN = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f4475DjtfZs = null;
                    this.f4485YbLdHgwGPDjtfZsN = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f4475DjtfZs = viewFindViewById;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m3487ixm() {
            if (this.f4484zyhKqkFVOX == null) {
                this.f4481qkFVOXoB = false;
            }
            return this.f4481qkFVOXoB;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean m3488puWeUzyhK(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f4481qkFVOXoB;
            if (z) {
                return true;
            }
            Behavior behavior = this.f4484zyhKqkFVOX;
            boolean zM3465zyhKqkFVOX = (behavior != null ? behavior.m3465zyhKqkFVOX(coordinatorLayout, view) : false) | z;
            this.f4481qkFVOXoB = zM3465zyhKqkFVOX;
            return zM3465zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m3489zyhKqkFVOX() {
            return this.f4485YbLdHgwGPDjtfZsN == null && this.f4487jtfZsNJMlC != -1;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m3490YbLdHgwGPDjtfZsN(int i) {
            m3495zyhKqkFVOX(i, false);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m3491zyhKq(Behavior behavior) {
            Behavior behavior2 = this.f4484zyhKqkFVOX;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.mo3451fZsNJMl();
                }
                this.f4484zyhKqkFVOX = behavior;
                this.f4489OXoBRSAaYbL = null;
                this.f4474EcrQTnpuWeUzy = true;
                if (behavior != null) {
                    behavior.mo3472qkFVOXoBRSAaY(this);
                }
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean m3492jtfZsNJMlC() {
            return this.f4478EcrQTnpuWeU;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Rect m3493qkFVOXoBRSAaY() {
            return this.f4490zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final boolean m3494OXoBRSAaYbL(View view, int i) {
            int iM4834EcrQTnpuWeUzy = GravityCompat.m4834EcrQTnpuWeUzy(((LayoutParams) view.getLayoutParams()).f4488qkFVOXoBRSAaY, i);
            return iM4834EcrQTnpuWeUzy != 0 && (GravityCompat.m4834EcrQTnpuWeUzy(this.f4483puWeUzyhK, i) & iM4834EcrQTnpuWeUzy) == iM4834EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m3495zyhKqkFVOX(int i, boolean z) {
            if (i == 0) {
                this.f4486zyhKq = z;
            } else {
                if (i != 1) {
                    return;
                }
                this.f4480RSAaYbLdHgwGP = z;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Behavior m3496oBRSAaY() {
            return this.f4484zyhKqkFVOX;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4474EcrQTnpuWeUzy = false;
            this.f4482ixm = 0;
            this.f4476RSAaYb = 0;
            this.f4491oBRSAaY = -1;
            this.f4487jtfZsNJMlC = -1;
            this.f4488qkFVOXoBRSAaY = 0;
            this.f4483puWeUzyhK = 0;
            this.f4490zyhKqkFVOX = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CoordinatorLayout_Layout);
            this.f4482ixm = typedArrayObtainStyledAttributes.getInteger(R.styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f4487jtfZsNJMlC = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f4476RSAaYb = typedArrayObtainStyledAttributes.getInteger(R.styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f4491oBRSAaY = typedArrayObtainStyledAttributes.getInteger(R.styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f4488qkFVOXoBRSAaY = typedArrayObtainStyledAttributes.getInt(R.styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f4483puWeUzyhK = typedArrayObtainStyledAttributes.getInt(R.styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            int i = R.styleable.CoordinatorLayout_Layout_layout_behavior;
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i);
            this.f4474EcrQTnpuWeUzy = zHasValue;
            if (zHasValue) {
                this.f4484zyhKqkFVOX = CoordinatorLayout.m3407Cixm(context, attributeSet, typedArrayObtainStyledAttributes.getString(i));
            }
            typedArrayObtainStyledAttributes.recycle();
            Behavior behavior = this.f4484zyhKqkFVOX;
            if (behavior != null) {
                behavior.mo3472qkFVOXoBRSAaY(this);
            }
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f4474EcrQTnpuWeUzy = false;
            this.f4482ixm = 0;
            this.f4476RSAaYb = 0;
            this.f4491oBRSAaY = -1;
            this.f4487jtfZsNJMlC = -1;
            this.f4488qkFVOXoBRSAaY = 0;
            this.f4483puWeUzyhK = 0;
            this.f4490zyhKqkFVOX = new Rect();
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4474EcrQTnpuWeUzy = false;
            this.f4482ixm = 0;
            this.f4476RSAaYb = 0;
            this.f4491oBRSAaY = -1;
            this.f4487jtfZsNJMlC = -1;
            this.f4488qkFVOXoBRSAaY = 0;
            this.f4483puWeUzyhK = 0;
            this.f4490zyhKqkFVOX = new Rect();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4474EcrQTnpuWeUzy = false;
            this.f4482ixm = 0;
            this.f4476RSAaYb = 0;
            this.f4491oBRSAaY = -1;
            this.f4487jtfZsNJMlC = -1;
            this.f4488qkFVOXoBRSAaY = 0;
            this.f4483puWeUzyhK = 0;
            this.f4490zyhKqkFVOX = new Rect();
        }
    }
}
